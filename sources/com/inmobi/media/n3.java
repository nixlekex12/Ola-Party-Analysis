package com.inmobi.media;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class n3 extends SQLiteOpenHelper {
    public static final /* synthetic */ int a = 0;

    public n3(@Nullable Context r4) {
        super(r4, "com.im_10.7.5.db", null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(@NotNull SQLiteDatabase r2) {
        Intrinsics.checkNotNullParameter(r2, "db");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(@NotNull SQLiteDatabase r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "db");
    }
}
