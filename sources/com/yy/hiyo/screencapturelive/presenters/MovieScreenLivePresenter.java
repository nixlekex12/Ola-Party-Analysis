package com.yy.hiyo.screencapturelive.presenters;

import com.yy.appbase.account.b;
import com.yy.hiyo.screencapturelive.livehandler.k;
import com.yy.hiyo.screenlive.base.ScreenLivePresenter;
import com.yy.hiyo.screenlive.base.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class MovieScreenLivePresenter extends ScreenLivePresenter {

    @NotNull
    public static final a i = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public MovieScreenLivePresenter() {
    }

    @Override // com.yy.hiyo.screenlive.base.ScreenLivePresenter
    @NotNull
    public f jf() {
        k.a r0 = k.a;
        if (getChannel().t3().K() != b.n()) goto L5;
        boolean r1 = true;
    L7:
        return r0.a(r1, this);
    L5:
        r1 = false;
        goto L7
    }
}
