package com.tp.adx.sdk.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.tp.adx.common.n;
import java.util.EnumSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class UrlHandler {
    public static final ResultActions h = null;
    public static final TPSchemeListener i = null;
    public EnumSet<UrlAction> a;
    public ResultActions b;
    public TPSchemeListener c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean g;

    public static class Builder {
        public EnumSet<UrlAction> a;
        public ResultActions b;
        public TPSchemeListener c;
        public boolean d;
        public String e;

        public Builder() {
            this.a = EnumSet.of(UrlAction.NOOP);
            this.b = UrlHandler.h;
            this.c = UrlHandler.i;
            this.d = false;
        }

        public UrlHandler build() {
            return new UrlHandler(this.a, this.b, this.c, this.d, this.e);
        }

        public Builder withDspCreativeId(String r1) {
            this.e = r1;
            return this;
        }

        public Builder withInnerSchemeListener(TPSchemeListener r1) {
            this.c = r1;
            return this;
        }

        public Builder withResultActions(ResultActions r1) {
            this.b = r1;
            return this;
        }

        public Builder withSupportedUrlActions(UrlAction r1, UrlAction... r2) {
            this.a = EnumSet.of(r1, r2);
            return this;
        }

        public Builder withSupportedUrlActions(EnumSet<UrlAction> r1) {
            this.a = EnumSet.copyOf(r1);
            return this;
        }

        public Builder withoutInnerBrowser() {
            this.d = true;
            return this;
        }
    }

    public interface ResultActions {
        void urlHandlingFailed(String r1, UrlAction r2);

        void urlHandlingSucceeded(String r1, UrlAction r2);
    }

    public interface TPSchemeListener {
        void onClose();

        void onFailLoad();

        void onFinishLoad();
    }

    public class a implements ResultActions {
        public a() {
        }

        @Override // com.tp.adx.sdk.util.UrlHandler.ResultActions
        public void urlHandlingFailed(String r1, UrlAction r2) {
        }

        @Override // com.tp.adx.sdk.util.UrlHandler.ResultActions
        public void urlHandlingSucceeded(String r1, UrlAction r2) {
        }
    }

    public class b implements TPSchemeListener {
        public b() {
        }

        @Override // com.tp.adx.sdk.util.UrlHandler.TPSchemeListener
        public void onClose() {
        }

        @Override // com.tp.adx.sdk.util.UrlHandler.TPSchemeListener
        public void onFailLoad() {
        }

        @Override // com.tp.adx.sdk.util.UrlHandler.TPSchemeListener
        public void onFinishLoad() {
        }
    }

    public class c implements UrlResolutionTask.a {
        public final /* synthetic */ Context a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ Iterable c;
        public final /* synthetic */ String d;
        public final /* synthetic */ UrlHandler e;

        public c(UrlHandler r1, Context r2, boolean r3, Iterable r4, String r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }
    }

    static {
        h = new a();
        i = new b();
    }

    public UrlHandler(EnumSet<UrlAction> r1, ResultActions r2, TPSchemeListener r3, boolean r4, String r5) {
        this.a = EnumSet.copyOf(r1);
        this.b = r2;
        this.c = r3;
        this.e = r4;
        this.d = r5;
        this.f = false;
        this.g = false;
    }

    public static /* synthetic */ boolean a(UrlHandler r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    public final void a(String r1, UrlAction r2, String r3) {
        Preconditions.checkNotNull(r3);
        if (r2 != null) goto L5;
        r2 = UrlAction.NOOP;
    L5:
        this.b.urlHandlingFailed(r1, r2);
    }

    public boolean handleResolvedUrl(Context r11, String r12, boolean r13, Iterable<String> r14) {
        if (TextUtils.isEmpty(r12) == false) goto L6;
        a(r12, null, "Attempted to handle empty url.");
        return false;
    L6:
        UrlAction r15 = UrlAction.NOOP;
        Uri r7 = Uri.parse(r12);
        Iterator<UrlAction> r8 = this.a.iterator();
    L8:
        if (r8.hasNext() == false) goto L22;
        UrlAction r9 = r8.next();
        if (r9.shouldTryHandlingUrl(r7) == false) goto L8;
        r9.handleUrl(this, r11, r7, r13, this.d);     // Catch: n -> L21
        if (this.f == true) goto L20;
        if (this.g == true) goto L20;
        if (UrlAction.IGNORE_ABOUT_SCHEME.equals(r9) == true) goto L20;
        if (UrlAction.HANDLE_TP_SCHEME.equals(r9) == true) goto L20;
        this.b.urlHandlingSucceeded(r7.toString(), r9);     // Catch: n -> L21
        this.f = true;     // Catch: n -> L21
    L20:
        return true;
    L21:
        r15 = r9;
        goto L8
    L22:
        a(r12, r15, "Link ignored. Unable to handle url: " + r12);
        return false;
    }

    public void handleUrl(Context r2, String r3) {
        Preconditions.checkNotNull(r2);
        handleUrl(r2, r3, true);
    }

    public void handleUrl(Context r2, String r3, boolean r4) {
        Preconditions.checkNotNull(r2);
        handleUrl(r2, r3, r4, null);
    }

    public void handleUrl(Context r8, String r9, boolean r10, Iterable<String> r11) {
        Preconditions.checkNotNull(r8);
        if (TextUtils.isEmpty(r9) == false) goto L6;
        a(r9, null, "Attempted to handle empty url.");
        return;
    L6:
        UrlResolutionTask.getResolvedUrl(r9, new c(this, r8, r10, r11, r9));
        this.g = true;
    }
}
