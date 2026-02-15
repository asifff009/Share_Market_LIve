package com.asif.livesharemarketupdate;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.StrictMode;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);

        // Simple way (no async)
        StrictMode.setThreadPolicy(
                new StrictMode.ThreadPolicy.Builder().permitAll().build());

        try {
            URL url = new URL("http://192.168.1.101/html_app/show.php");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));

            StringBuilder result = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                result.append(line);
            }

            reader.close();

            JSONObject jsonObject = new JSONObject(result.toString());
            JSONArray dataArray = jsonObject.getJSONArray("data");

            StringBuilder displayText = new StringBuilder();

            for (int i = 0; i < dataArray.length(); i++) {
                JSONObject obj = dataArray.getJSONObject(i);

                displayText.append("Name: ")
                        .append(obj.getString("name"))
                        .append("\nPrice: ")
                        .append(obj.getString("price"))
                        .append("\nChange: ")
                        .append(obj.getString("price_change"))
                        .append(" (")
                        .append(obj.getString("percent"))
                        .append(")\n\n");
            }

            textView.setText(displayText.toString());

        } catch (Exception e) {
            textView.setText("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
