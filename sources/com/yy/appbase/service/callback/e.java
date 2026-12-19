package com.yy.appbase.service.callback;

import androidx.annotation.MainThread;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface e {
    @MainThread
    void a(Map<Long, Boolean> r1);

    @MainThread
    void onFailed();
}
