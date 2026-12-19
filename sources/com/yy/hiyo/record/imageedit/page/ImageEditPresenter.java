package com.yy.hiyo.record.imageedit.page;

import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ImageEditPresenter extends BasePresenter<h> {

    @NotNull
    public static final a b = null;

    @NotNull
    private com.yy.appbase.safelivedata.a<String> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public ImageEditPresenter() {
        this.a = new com.yy.appbase.safelivedata.a();
    }
}
