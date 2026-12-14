package br.com.luiz.trestelas;

import android.app.Activity;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {
    private EditText nameInput;
    private TextView cityResponse;
    private TextView colorResponse;
    // Valores puros (sem "Cidade: " / "Cor favorita: "), usados para salvar no banco.
    private String cidade = "";
    private String cor = "";

    private RespostaDao dao;
    private final RespostaAdapter adapter = new RespostaAdapter();

    // Declarado como campo: registrado em toda criação da Activity, antes de onCreate.
    private final ActivityResultLauncher<Intent> thirdLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == Activity.RESULT_OK) {
                    Intent data = result.getData();
                    String color = data == null ? "" : NavigationData.safe(
                            data.getStringExtra(NavigationData.COLOR)).trim();
                    cor = color;
                    colorResponse.setText(color.isEmpty()
                            ? getString(R.string.no_color)
                            : getString(R.string.color_response, color));
                } else if (result.getResultCode() == Activity.RESULT_CANCELED) {
                    cor = "";
                    colorResponse.setText(R.string.no_color);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        dao = new RespostaDao(this);
        ScreenInsets.apply(findViewById(R.id.screen));
        nameInput = findViewById(R.id.name_input);
        cityResponse = findViewById(R.id.city_response);
        colorResponse = findViewById(R.id.color_response);

        RecyclerView savedList = findViewById(R.id.saved_list);
        savedList.setLayoutManager(new LinearLayoutManager(this));
        savedList.setAdapter(adapter);

        if (savedInstanceState == null) {
            // A Second envia os dados a uma NOVA instância da Home via Intent.
            Intent intent = getIntent();
            nameInput.setText(NavigationData.safe(intent.getStringExtra(NavigationData.NAME)));
            String city = intent.getStringExtra(NavigationData.CITY);
            if (city != null) {
                cidade = city;
                cityResponse.setText(getString(R.string.city_response, city));
            }
            cor = NavigationData.safe(intent.getStringExtra(NavigationData.COLOR));
            String previousColor = intent.getStringExtra(NavigationData.COLOR_RESPONSE);
            if (previousColor != null) colorResponse.setText(previousColor);
        } else {
            cityResponse.setText(savedInstanceState.getString("cityResponse"));
            colorResponse.setText(savedInstanceState.getString("colorResponse"));
            cidade = NavigationData.safe(savedInstanceState.getString("cidade"));
            cor = NavigationData.safe(savedInstanceState.getString("cor"));
        }

        findViewById(R.id.open_second).setOnClickListener(view -> {
            Intent intent = new Intent(this, SecondActivity.class);
            intent.putExtra(NavigationData.NAME, nameInput.getText().toString().trim());
            // Preserva também a resposta da Third quando a Second criar outra Home.
            intent.putExtra(NavigationData.COLOR_RESPONSE, colorResponse.getText().toString());
            intent.putExtra(NavigationData.COLOR, cor);
            startActivity(intent);
        });
        findViewById(R.id.open_third).setOnClickListener(view -> {
            Intent intent = new Intent(this, ThirdActivity.class);
            intent.putExtra(NavigationData.NAME, nameInput.getText().toString().trim());
            thirdLauncher.launch(intent);
        });
        findViewById(R.id.save_responses).setOnClickListener(view -> salvar());

        carregar();
    }

    private void salvar() {
        String nome = nameInput.getText().toString().trim();
        try {
            RespostaValidador.validar(nome, cidade, cor);
            dao.adicionar(new Resposta(nome, cidade.trim(), cor.trim()));
            carregar();
        } catch (DadosInvalidosException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        } catch (SQLiteException e) {
            Log.e("DB", "Falha ao salvar", e);
            Toast.makeText(this, R.string.save_error, Toast.LENGTH_LONG).show();
        }
    }

    private void carregar() {
        try {
            adapter.atualizar(dao.listar());
        } catch (SQLiteException e) {
            Log.e("DB", "Falha ao listar", e);
            Toast.makeText(this, R.string.load_error, Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        outState.putString("cityResponse", cityResponse.getText().toString());
        outState.putString("colorResponse", colorResponse.getText().toString());
        outState.putString("cidade", cidade);
        outState.putString("cor", cor);
        super.onSaveInstanceState(outState);
    }
}
