package com.linecorp.linesdk.auth.internal;

import android.R;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.content.ContextCompat;
import com.linecorp.linesdk.LineAccessToken;
import com.linecorp.linesdk.LineApiError;
import com.linecorp.linesdk.LineApiResponseCode;
import com.linecorp.linesdk.LineCredential;
import com.linecorp.linesdk.LineProfile;
import com.linecorp.linesdk.a.e;
import com.linecorp.linesdk.a.f;
import com.linecorp.linesdk.auth.LineAuthenticationConfig;
import com.linecorp.linesdk.auth.LineLoginResult;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class c {

    @NonNull
    final LineAuthenticationActivity a;

    @NonNull
    final LineAuthenticationConfig b;

    @NonNull
    final com.linecorp.linesdk.a.a.b c;

    @NonNull
    final com.linecorp.linesdk.a.a.d d;

    @NonNull
    final com.linecorp.linesdk.auth.internal.a e;

    @NonNull
    final com.linecorp.linesdk.a.a f;

    @Nullable
    final String[] g;

    @NonNull
    final d h;

    private class a extends AsyncTask<String, Void, LineLoginResult> {
        final /* synthetic */ c a;

        private a(c r1) {
            this.a = r1;
        }

        /* synthetic */ a(c r1, byte r2) {
            this(r1);
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ LineLoginResult doInBackground(@Nullable String[] r12) {
            String[] r13 = r12;
            if (r13 != null) goto L5;
        L7:
            String r14 = null;
        L8:
            d r0 = this.a.h;
            f r1 = r0.a;
            String r2 = r0.b;
            if (TextUtils.isEmpty(r14) == true) goto L25;
            if (r1 == null) goto L25;
            if (TextUtils.isEmpty(r2) == true) goto L25;
            c r3 = this.a;
            com.linecorp.linesdk.a.a.b r4 = r3.c;
            String r5 = r3.b.getChannelId();
            Uri r6 = r4.a.buildUpon().appendPath("oauth").appendPath("accessToken").build();
            HashMap r7 = new HashMap(5);
            r7.put("grant_type", "authorization_code");
            r7.put("code", r14);
            r7.put("redirect_uri", r2);
            r7.put("client_id", r5);
            r7.put("otp", r1.b);
            com.linecorp.linesdk.a r15 = r4.b.a(r6, Collections.emptyMap(), r7, com.linecorp.linesdk.a.a.b.d);
            if (r15.g() == false) goto L17;
            e r16 = (e) r15.e();
            com.linecorp.linesdk.a.d r8 = r16.a;
            com.linecorp.linesdk.a<LineProfile> r9 = this.a.d.a(r8);
            if (r9.g() == false) goto L21;
            this.a.f.d(r8);
            return new LineLoginResult(r9.e(), new LineCredential(new LineAccessToken(r8.a, r8.b, r8.c), r16.b));
        L21:
            return c.a(r9);
        L17:
            return c.a(r15);
        L25:
            return new LineLoginResult(LineApiResponseCode.INTERNAL_ERROR, new LineApiError("Requested data is missing."));
        L5:
            if (r13.length != 1) goto L7;
            r14 = r13[0];
            goto L8
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ void onPostExecute(@NonNull LineLoginResult r4) {
            c r0 = this.a;
            d r1 = r0.h;
            r1.d = d.a.d;
            LineAuthenticationActivity r2 = r0.a;
            r2.c(r4);
        }
    }

    private class b implements Runnable {
        final /* synthetic */ c a;

        private b(c r1) {
            this.a = r1;
        }

        /* synthetic */ b(c r1, byte r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        @MainThread
        public final void run() {
            c r0 = this.a;
            if (r0.h.d != d.a.c) goto L5;
            return;
        L5:
            if (r0.a.isFinishing() == true) goto L10;
            this.a.a.c(LineLoginResult.CANCEL);
            return;
        }
    }

    /* JADX INFO: renamed from: com.linecorp.linesdk.auth.internal.c$c, reason: collision with other inner class name */
    private class AsyncTaskC0595c extends AsyncTask<Void, Void, com.linecorp.linesdk.a<f>> {
        final /* synthetic */ c a;

        private AsyncTaskC0595c(c r1) {
            this.a = r1;
        }

        /* synthetic */ AsyncTaskC0595c(c r1, byte r2) {
            this(r1);
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ com.linecorp.linesdk.a<f> doInBackground(@Nullable Void[] r5) {
            c r6 = this.a;
            com.linecorp.linesdk.a.a.b r0 = r6.c;
            String r7 = r6.b.getChannelId();
            Uri r1 = r0.a.buildUpon().appendPath("oauth").appendPath("otp").build();
            HashMap r2 = new HashMap(1);
            r2.put("client_id", r7);
            return r0.b.a(r1, Collections.emptyMap(), r2, com.linecorp.linesdk.a.a.b.c);
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ void onPostExecute(@NonNull com.linecorp.linesdk.a<f> r12) {
            com.linecorp.linesdk.a<f> r13 = r12;
            if (r13.g() == true) goto L6;
            c r0 = this.a;
            r0.h.d = d.a.d;
            r0.a.c(c.a(r13));
            return;
        L6:
            f r14 = r13.e();
            c r1 = this.a;
            r1.h.a = r14;
            com.linecorp.linesdk.auth.internal.a r2 = r1.e;     // Catch: ActivityNotFoundException -> L53
            LineAuthenticationActivity r3 = r1.a;     // Catch: ActivityNotFoundException -> L53
            LineAuthenticationConfig r4 = r1.b;     // Catch: ActivityNotFoundException -> L53
            String[] r5 = r1.g;     // Catch: ActivityNotFoundException -> L53
            byte[] r6 = new byte[8];     // Catch: ActivityNotFoundException -> L53
            long r7 = new SecureRandom().nextLong();     // Catch: ActivityNotFoundException -> L53
            int r9 = 0;
        L8:
            if (r9 >= 8) goto L10;
            r6[r9] = (byte) r7;     // Catch: ActivityNotFoundException -> L53
            r7 = r7 >> 8;     // Catch: ActivityNotFoundException -> L53
            r9 = r9 + 1;     // Catch: ActivityNotFoundException -> L53
            goto L8
        L10:
            String r8 = Base64.encodeToString(r6, 11);     // Catch: ActivityNotFoundException -> L53
            r2.a.c = r8;     // Catch: ActivityNotFoundException -> L53
            String r10 = "intent://result#Intent;package=" + r3.getPackageName() + ";scheme=lineauth;end";     // Catch: ActivityNotFoundException -> L53
            Uri.Builder r15 = r4.getWebLoginPageUrl().buildUpon().appendQueryParameter("response_type", "code").appendQueryParameter("client_id", r4.getChannelId()).appendQueryParameter("state", r8).appendQueryParameter("otpId", r14.a).appendQueryParameter("redirect_uri", r10);     // Catch: ActivityNotFoundException -> L53
            if (r5 != null) goto L13;
        L15:
            Uri r16 = r15.build();     // Catch: ActivityNotFoundException -> L53
            boolean r11 = r4.isLineAppAuthenticationDisabled();     // Catch: ActivityNotFoundException -> L53
            CustomTabsIntent r17 = new CustomTabsIntent.b().m(ContextCompat.getColor(r3, R.color.white)).a();     // Catch: ActivityNotFoundException -> L53
            Intent r18 = r17.a.setData(r16);     // Catch: ActivityNotFoundException -> L53
            Bundle r19 = r17.b;     // Catch: ActivityNotFoundException -> L53
            com.linecorp.linesdk.auth.internal.b r20 = com.linecorp.linesdk.auth.internal.b.a(r3);     // Catch: ActivityNotFoundException -> L53
            if (r20 != null) goto L19;
            com.linecorp.linesdk.auth.internal.a.C0594a r110 = new com.linecorp.linesdk.auth.internal.a.C0594a(r18, r19, false);     // Catch: ActivityNotFoundException -> L53
        L45:
            com.linecorp.linesdk.auth.internal.a.b r21 = new com.linecorp.linesdk.auth.internal.a.b(r110.a, r110.b, r10, r110.c);     // Catch: ActivityNotFoundException -> L53
            if (r21.d == false) goto L48;
            this.a.a.startActivity(r21.a, r21.b);     // Catch: ActivityNotFoundException -> L53
        L49:
            this.a.h.b = r21.c;     // Catch: ActivityNotFoundException -> L53
            return;
        L48:
            this.a.a.startActivityForResult(r21.a, 3, r21.b);     // Catch: ActivityNotFoundException -> L53
            goto L49
        L19:
            if (r11 == true) goto L36;
            com.linecorp.linesdk.auth.internal.b r22 = com.linecorp.linesdk.auth.internal.a.b;     // Catch: ActivityNotFoundException -> L53
            if (r22 == null) goto L33;
            int r23 = r20.a;     // Catch: ActivityNotFoundException -> L53
            int r24 = r22.a;     // Catch: ActivityNotFoundException -> L53
            if (r23 == r24) goto L26;
            if (r23 < r24) goto L33;
        L25:
            boolean r25 = true;
        L34:
            if (r25 == false) goto L36;
            boolean r26 = true;
        L38:
            if (r26 == false) goto L40;
            Intent r27 = new Intent("android.intent.action.VIEW");     // Catch: ActivityNotFoundException -> L53
            r27.setData(r16);     // Catch: ActivityNotFoundException -> L53
            r27.setPackage("jp.naver.line.android");     // Catch: ActivityNotFoundException -> L53
            r110 = new com.linecorp.linesdk.auth.internal.a.C0594a(r27, r19, true);     // Catch: ActivityNotFoundException -> L53
            goto L45
        L40:
            List<Intent> r28 = com.linecorp.linesdk.auth.internal.a.a(r16, r3.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 0), r18.getExtras());     // Catch: ActivityNotFoundException -> L53
            int r29 = r28.size();     // Catch: ActivityNotFoundException -> L53
            if (r29 == 0) goto L52;
            if (r29 != 1) goto L44;
            r110 = new com.linecorp.linesdk.auth.internal.a.C0594a(r28.get(0), r19, false);     // Catch: ActivityNotFoundException -> L53
            goto L45
        L44:
            Intent r111 = Intent.createChooser(r28.remove(0), null);     // Catch: ActivityNotFoundException -> L53
            r111.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) r28.toArray(new Parcelable[r28.size()]));     // Catch: ActivityNotFoundException -> L53
            r110 = new com.linecorp.linesdk.auth.internal.a.C0594a(r111, r19, false);     // Catch: ActivityNotFoundException -> L53
            goto L45
        L52:
            throw new ActivityNotFoundException("Activity for LINE log-in is not found. uri=" + r16);     // Catch: ActivityNotFoundException -> L53
        L26:
            int r30 = r20.b;     // Catch: ActivityNotFoundException -> L53
            int r31 = r22.b;     // Catch: ActivityNotFoundException -> L53
            if (r30 == r31) goto L31;
            if (r30 < r31) goto L33;
        L31:
            if (r20.c >= r22.c) goto L25;
        L33:
            r25 = false;
        L36:
            r26 = false;
            goto L38
        L13:
            if (r5.length <= 0) goto L15;
            r15.appendQueryParameter("scope", TextUtils.join(" ", r5));     // Catch: ActivityNotFoundException -> L53
        L53:
            e = move-exception;
            c r32 = this.a;
            r32.h.d = d.a.d;
            r32.a.c(new LineLoginResult(LineApiResponseCode.INTERNAL_ERROR, new LineApiError(e)));
        }
    }

    @VisibleForTesting
    private c(@NonNull LineAuthenticationActivity r1, @NonNull LineAuthenticationConfig r2, @NonNull com.linecorp.linesdk.a.a.b r3, @NonNull com.linecorp.linesdk.a.a.d r4, @NonNull com.linecorp.linesdk.auth.internal.a r5, @NonNull com.linecorp.linesdk.a.a r6, @NonNull d r7, @Nullable String[] r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.h = r7;
        this.g = r8;
    }

    c(@NonNull LineAuthenticationActivity r10, @NonNull LineAuthenticationConfig r11, @NonNull d r12, @Nullable String[] r13) {
        this(r10, r11, new com.linecorp.linesdk.a.a.b(r10.getApplicationContext(), r11.getEndPointBaseUrl()), new com.linecorp.linesdk.a.a.d(r10.getApplicationContext(), r11.getEndPointBaseUrl()), new com.linecorp.linesdk.auth.internal.a(r12), new com.linecorp.linesdk.a.a(r10.getApplicationContext(), r11.getChannelId()), r12, r13);
    }

    static /* synthetic */ LineLoginResult a(com.linecorp.linesdk.a r2) {
        return new LineLoginResult(r2.d(), r2.c());
    }
}
