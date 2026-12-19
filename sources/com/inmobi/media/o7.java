package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class o7 extends ea {

    @NotNull
    public final g7 y;

    public o7(@NotNull String r11, @NotNull g7 r12) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super("POST", r11, null, true, null, "application/json", false, 64);
        this.y = r12;
    }

    public final fa a(String r4) {
        fa r0 = new fa();
        r0.c = new ca(g4.u, r4);
        return r0;
    }

    public final String b(String r4) {
        File r0 = new File(r4);
        StringBuilder r5 = new StringBuilder();
        BufferedReader r1 = new BufferedReader(new FileReader(r0));     // Catch: IOException -> L9
    L4:
        String r2 = r1.readLine();     // Catch: IOException -> L9
        if (r2 == null) goto L7;
        r5.append(r2);     // Catch: IOException -> L9
        r5.append('\n');     // Catch: IOException -> L9
        goto L4
    L7:
        r1.close();     // Catch: IOException -> L9
    L11:
        String r6 = r5.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "stringBuilder.toString()");
        return r6;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    }

    @Override // com.inmobi.media.ea
    public void f() {
        super.f();
        this.t = false;
        this.u = false;
        this.x = false;
        this.l = new JSONObject(b(this.y.a));     // Catch: JSONException -> L5 IOException -> L6 FileNotFoundException -> L8
    L13:
        return;
    L8:
        String r0 = "File - " + this.y.a + " not found";
    L9:
        a(a(r0));
        return;
    L6:
        String r1 = this.y.a;
        String r2 = "IOException while reading file - ";
    L7:
        r0 = Intrinsics.o(r2, r1);
    L5:
        r1 = this.y.a;
        r2 = "JSON exception while parsing file - ";
        goto L7
    }
}
