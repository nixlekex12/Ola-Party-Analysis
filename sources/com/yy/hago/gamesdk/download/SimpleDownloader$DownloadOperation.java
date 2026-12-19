package com.yy.hago.gamesdk.download;

import android.annotation.SuppressLint;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
@SuppressLint({"ParcelCreator"})
public final class SimpleDownloader$DownloadOperation extends AsyncTask<String, Void, String> implements Parcelable {

    @NotNull
    private final String TAG;

    @Nullable
    private a callback;

    @NotNull
    private String dest;
    private int tag;

    @NotNull
    private String url;

    public SimpleDownloader$DownloadOperation() {
        this.TAG = "SimpleDownloader";
        this.url = "";
        this.dest = "";
    }

    public SimpleDownloader$DownloadOperation(@NotNull String r3, @NotNull String r4, @NotNull a r5, int r6) {
        Intrinsics.g(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.g(r4, "dest");
        Intrinsics.g(r5, "callback");
        this();
        Log.i(this.TAG, "init");
        this.url = r3;
        this.dest = r4;
        this.callback = r5;
        this.tag = r6;
    }

    public final void cancel() {
        this.callback = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ String doInBackground(String[] r1) {
        return doInBackground2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    protected String doInBackground2(@NotNull String... r9) {
        Intrinsics.g(r9, "params");
        Log.i(this.TAG, "doInBackground start " + this.url + ' ' + this.dest);
        File r10 = new File(this.dest);     // Catch: Exception -> L23
        if (r10.exists() == false) goto L6;
        r10.delete();     // Catch: Exception -> L23
    L6:
        String r0 = this.dest;     // Catch: Exception -> L23
        int r2 = h.n0(r0, "/", 0, false, 6, null);     // Catch: Exception -> L23
        if (r0 == null) goto L22;
        String r1 = r0.substring(0, r2);     // Catch: Exception -> L23
        Intrinsics.d(r1, "(this as java.lang.Strin…ing(startIndex, endIndex)");     // Catch: Exception -> L23
        File r3 = new File(r1);     // Catch: Exception -> L23
        if (r3.exists() == true) goto L11;
        r3.mkdirs();     // Catch: Exception -> L23
    L11:
        r10.createNewFile();     // Catch: Exception -> L23
        ResponseBody r11 = new OkHttpClient().newCall(new Request.Builder().url(this.url).build()).execute().body();     // Catch: Exception -> L23
        if (r11 != null) goto L14;
        Intrinsics.r();     // Catch: Exception -> L23
    L14:
        InputStream r12 = r11.byteStream();     // Catch: Exception -> L23
        FileOutputStream r4 = new FileOutputStream(this.dest);     // Catch: Exception -> L23
        byte[] r5 = new byte[Segment.SHARE_MINIMUM];     // Catch: Exception -> L23
    L15:
        int r6 = r12.read(r5);     // Catch: Exception -> L23
        if (r6 <= 0) goto L18;
        r4.write(r5, 0, r6);     // Catch: Exception -> L23
        goto L15
    L18:
        r4.close();     // Catch: Exception -> L23
        Log.i(this.TAG, "doInBackground done " + this.url + ' ' + this.dest);
        return "success";
    L22:
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");     // Catch: Exception -> L23
    L23:
        e = move-exception;
        Log.e(this.TAG, "doInBackground error", e);
        return "error";
    }

    @Nullable
    public final a getCallback() {
        return this.callback;
    }

    @NotNull
    public final String getDest() {
        return this.dest;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    public final int getTag() {
        return this.tag;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(String r1) {
        onPostExecute2(r1);
    }

    /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
    protected void onPostExecute2(@NotNull String r5) {
        Intrinsics.g(r5, "result");
        if (Intrinsics.c(r5, "success") == false) goto L7;
        a r6 = this.callback;
        if (r6 == null) goto L11;
        r6.b(this.url, this.dest, this.tag);
        return;
    L11:
        return;
    L7:
        a r7 = this.callback;
        if (r7 == null) goto L13;
        r7.c(this.url, 1, this.dest, this.tag);
        return;
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onProgressUpdate(Void[] r1) {
        onProgressUpdate2(r1);
    }

    /* JADX INFO: renamed from: onProgressUpdate, reason: avoid collision after fix types in other method */
    protected void onProgressUpdate2(@NotNull Void... r2) {
        Intrinsics.g(r2, "values");
    }

    public final void setCallback(@Nullable a r1) {
        this.callback = r1;
    }

    public final void setDest(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.dest = r2;
    }

    public final void setTag(int r1) {
        this.tag = r1;
    }

    public final void setUrl(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.url = r2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.g(r1, "parcel");
        r1.writeString(this.url);
        r1.writeString(this.dest);
    }
}
