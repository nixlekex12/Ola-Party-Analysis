package com.yy.base;

import android.app.Application;
import androidx.core.content.FileProvider;

/* JADX INFO: loaded from: classes5.dex */
public class FrameWorksFileProvider extends FileProvider {
    public FrameWorksFileProvider() {
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public boolean onCreate() {
        b.b((Application) getContext().getApplicationContext());
        return true;
    }
}
