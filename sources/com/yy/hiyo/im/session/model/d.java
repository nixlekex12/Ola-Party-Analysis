package com.yy.hiyo.im.session.model;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends ChatSession<com.yy.hiyo.im.session.bean.b> {

    @NotNull
    public static final a V = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        V = new a(null);
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        w0(true);
        T(1);
        v0(x0.k(R.string.title_bbs_same_city));
        o0("-11");
        t0(x0.k(R.string.im_subtitle_bbs_same_city));
        u0(System.currentTimeMillis());
        l0(System.currentTimeMillis());
        y0(1);
        Z(R.drawable.icon_bbs_location);
    }
}
