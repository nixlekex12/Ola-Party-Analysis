package com.yy.transvod.player.common;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes10.dex */
public interface IYYThread {

    public interface Callback {
        void handleMessage(Message r1);

        void onPause();

        void onResume();

        void onStart();

        void onStop();
    }

    boolean checkOnCurrentThread();

    void clearMessageQueue();

    Handler getHandle();

    int getStatus();

    void pause();

    void removeMessages(int r1);

    void resume();

    boolean sendEmptyMessage(int r1);

    boolean sendEmptyMessageDelayed(int r1, long r2);

    boolean sendMessage(Message r1);

    boolean sendMessage(Runnable r1);

    boolean sendMessageDelayed(Message r1, long r2);

    void setCallback(Callback r1);

    void setName(String r1);

    void setPriority(int r1);

    void start();

    void stopAndrelease();
}
