package com.vishal.aidl_service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;

import androidx.annotation.Nullable;

import com.vishal.vehiclesim.IVehicalSimService;

public class VehicleSimService extends Service {
    private static final String TAG = "VehicleSimService";

    private final IBinder binder = new IVehicalSimService.Stub() {
        @Override
        public float getSpeed() throws RemoteException {
            float speed = 65.5f;
            Log.i(TAG, "getSpeed() called via AIDL IPC, returning: " + speed);
            return speed;
        }
    };

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        Log.i(TAG, "onBind called with intent action: " + (intent != null ? intent.getAction() : "null"));
        return binder;
    }
}
