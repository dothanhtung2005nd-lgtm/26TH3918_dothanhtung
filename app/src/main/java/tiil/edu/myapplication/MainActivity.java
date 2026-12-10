package tiil.edu.myapplication;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {

    val context = LocalContext.current

    Column(
            modifier = modifier
                    .fillMaxSize()
                    .background(Color.White)
    ) {

        // Thanh tieu de
        Text(
                text = "Hello World",
                color = Color.White,
                modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.DarkGray)
                        .padding(16.dp)
        )

        // Nut THOAT
        Button(
                onClick = {
                        (context as? android.app.Activity)?.finish()
            },
        modifier = Modifier
                .padding(top = 25.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            Text(text = "THOÁT")
        }

        // Nut XIN CHAO
        Button(
                onClick = {
                        Toast.makeText(
                                context,
                                "Bạn vừa bấm nút xin chào",
                                Toast.LENGTH_LONG
                        ).show()
                },
                modifier = Modifier
                        .padding(top = 10.dp)
                        .align(Alignment.CenterHorizontally)
        ) {
            Text(text = "XIN CHÀO")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HelloAndroidTheme {
        Greeting("Android")
    }
}