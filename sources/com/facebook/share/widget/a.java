package com.facebook.share.widget;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.c0;
import com.facebook.internal.f;
import com.facebook.internal.h;
import com.facebook.internal.i;
import com.facebook.l;
import com.facebook.share.internal.MessageDialogFeature;
import com.facebook.share.internal.c;
import com.facebook.share.internal.e;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends ShareDialog {
    private static final int o = 0;
    private boolean n;

    /* JADX INFO: renamed from: com.facebook.share.widget.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0338a {
    }

    private class b extends i<ShareContent<?, ?>, com.facebook.share.a>.b {
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.facebook.share.widget.a$b$a, reason: collision with other inner class name */
        class C0339a implements h.a {
            final /* synthetic */ com.facebook.internal.a a;
            final /* synthetic */ ShareContent b;
            final /* synthetic */ boolean c;
            final /* synthetic */ b d;

            C0339a(b r1, com.facebook.internal.a r2, ShareContent r3, boolean r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // com.facebook.internal.h.a
            public Bundle a() {
                return com.facebook.share.internal.b.c(this.a.c(), this.b, this.c);
            }

            @Override // com.facebook.internal.h.a
            public Bundle getParameters() {
                return c.g(this.a.c(), this.b, this.c);
            }
        }

        private b(a r1) {
            this.c = r1;
            super(r1);
        }

        /* synthetic */ b(a r1, C0338a r2) {
            this(r1);
        }

        @Override // com.facebook.internal.i.b
        public /* bridge */ /* synthetic */ boolean a(ShareContent<?, ?> r1, boolean r2) {
            return d(r1, r2);
        }

        @Override // com.facebook.internal.i.b
        public /* bridge */ /* synthetic */ com.facebook.internal.a b(ShareContent<?, ?> r1) {
            return e(r1);
        }

        public boolean d(ShareContent r1, boolean r2) {
            if (r1 != null) goto L4;
        L6:
            return false;
        L4:
            if (a.s(r1.getClass()) == false) goto L6;
            return true;
        }

        public com.facebook.internal.a e(ShareContent r4) {
            e.m(r4);
            com.facebook.internal.a r0 = this.c.e();
            boolean r1 = this.c.t();
            a.w(a.v(this.c), r4, r0);
            h.j(r0, new C0339a(this, r0, r4, r1), a.x(r4.getClass()));
            return r0;
        }
    }

    static {
        o = CallbackManagerImpl.RequestCodeOffset.Message.toRequestCode();
    }

    a(Activity r1, int r2) {
        super(r1, r2);
        com.facebook.share.internal.h.y(r2);
    }

    a(Fragment r2, int r3) {
        this(new c0(r2), r3);
    }

    a(androidx.fragment.app.Fragment r2, int r3) {
        this(new c0(r2), r3);
    }

    private a(c0 r1, int r2) {
        super(r1, r2);
        com.facebook.share.internal.h.y(r2);
    }

    public static boolean s(Class<? extends ShareContent<?, ?>> r0) {
        f r1 = y(r0);
        if (r1 != null) goto L5;
    L7:
        return false;
    L5:
        if (h.b(r1) == false) goto L7;
        return true;
    }

    static /* synthetic */ Activity v(a r0) {
        return r0.f();
    }

    static /* synthetic */ void w(Context r0, ShareContent r1, com.facebook.internal.a r2) {
        z(r0, r1, r2);
    }

    static /* synthetic */ f x(Class r0) {
        return y(r0);
    }

    private static f y(Class<? extends ShareContent> r1) {
        if (ShareLinkContent.class.isAssignableFrom(r1) == true) goto L5;
        return null;
    L5:
        return MessageDialogFeature.MESSAGE_DIALOG;
    }

    private static void z(Context r3, ShareContent r4, com.facebook.internal.a r5) {
        f r0 = y(r4.getClass());
        if (r0 != MessageDialogFeature.MESSAGE_DIALOG) goto L6;
        String r1 = "status";
    L12:
        com.facebook.appevents.c0 r2 = new com.facebook.appevents.c0(r3);
        Bundle r6 = new Bundle();
        r6.putString("fb_share_dialog_content_type", r1);
        r6.putString("fb_share_dialog_content_uuid", r5.c().toString());
        r6.putString("fb_share_dialog_content_page_id", r4.getPageId());
        r2.g("fb_messenger_share_dialog_show", r6);
        return;
    L6:
        if (r0 != MessageDialogFeature.MESSENGER_GENERIC_TEMPLATE) goto L9;
        r1 = "GenericTemplate";
        goto L12
    L9:
        if (r0 != MessageDialogFeature.MESSENGER_MEDIA_TEMPLATE) goto L11;
        r1 = "MediaTemplate";
        goto L12
    L11:
        r1 = "unknown";
        goto L12
    }

    @Override // com.facebook.share.widget.ShareDialog, com.facebook.internal.i
    protected com.facebook.internal.a e() {
        return new com.facebook.internal.a(h());
    }

    @Override // com.facebook.share.widget.ShareDialog, com.facebook.internal.i
    protected List<i<ShareContent<?, ?>, com.facebook.share.a>.b> g() {
        ArrayList r0 = new ArrayList();
        r0.add(new b(this, null));
        return r0;
    }

    @Override // com.facebook.share.widget.ShareDialog, com.facebook.internal.i
    protected void l(CallbackManagerImpl r2, l<com.facebook.share.a> r3) {
        com.facebook.share.internal.h.w(h(), r2, r3);
    }

    @Override // com.facebook.share.widget.ShareDialog
    public boolean t() {
        return this.n;
    }
}
