package com.vishal.aidl_vehicle_sim;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.vishal.vehiclesim.IVehicalSimService;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_activity_main);
    }

    private IVehicalSimService vehicalSimService;
    private final ServiceConnection mConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            Log.i("TAG", "Service connected");
            vehicalSimService = IVehicalSimService.Stub.asInterface(service);
            try {
                float speed = vehicalSimService.getSpeed();
                Log.i("TAG","Speed "+speed);
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            Log.i("TAG", "Service disconnected");
        }
    };
    @Override
    protected void onStart() {
        super.onStart();
        Log.i("TAG", "App started");
        Intent intent = new Intent("IVehicleSimService");
        intent.setPackage("com.vishal.aidl_service");

        boolean status = bindService(intent,mConnection, BIND_AUTO_CREATE);
        Log.i("TAG", "Service status "+status);

    }

    @Override
    protected void onStop() {
        unbindService(mConnection);
        super.onStop();
    }
}
