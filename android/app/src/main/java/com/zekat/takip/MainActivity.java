package com.zekat.takip;

import android.os.Bundle;
import android.view.WindowManager;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Ekran görüntüsünü ve "son uygulamalar" önizlemesini engeller.
        // Ekran görüntüsü almak isterseniz aşağıdaki satırın başına // koyup yeniden derleyin.
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
    }
}
