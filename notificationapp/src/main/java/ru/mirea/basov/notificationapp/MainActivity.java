package ru.mirea.basov.notificationapp;

import static android.Manifest.permission.POST_NOTIFICATIONS;import android.Manifest;import android.app.NotificationChannel;import android.content.pm.PackageManager;import android.os.Build;import android.os.Bundle;import android.util.Log;import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.RequiresApi;import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;import androidx.core.app.NotificationCompat;import androidx.core.app.NotificationManagerCompat;import androidx.core.content.ContextCompat;import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private static final String CHANNEL_ID = "com.mirea.asd.notification.ANDROID";
    private int PermissionCode = 200;
    @RequiresApi(api = Build.VERSION_CODES.TIRAMISU)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        if (ContextCompat.checkSelfPermission(this, POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) {
            Log.d(MainActivity.class.getSimpleName().toString(), "Разрешения получены");
        } else {
            Log.d(MainActivity.class.getSimpleName().toString(), "Нет разрешений!");
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, PermissionCode);
        }
    }
    public void onClickSendNotification (View view)

    {
    }
}