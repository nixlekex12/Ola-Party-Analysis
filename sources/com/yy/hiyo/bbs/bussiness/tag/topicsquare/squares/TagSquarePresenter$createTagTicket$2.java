package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import androidx.lifecycle.LiveData;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class TagSquarePresenter$createTagTicket$2 extends Lambda implements Function0<LiveData<Integer>> {
    public static final TagSquarePresenter$createTagTicket$2 INSTANCE = null;

    static {
        INSTANCE = new TagSquarePresenter$createTagTicket$2();
    }

    TagSquarePresenter$createTagTicket$2() {
        super(0);
    }

    public static /* synthetic */ Integer a(com.yy.hiyo.bbs.base.bean.b r0) {
        return invoke$lambda$0(r0);
    }

    private static final Integer invoke$lambda$0(com.yy.hiyo.bbs.base.bean.b r0) {
        return Integer.valueOf(r0.d());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final LiveData<Integer> invoke() {
        return androidx.lifecycle.c0.a(((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).w1(), new x());
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ LiveData<Integer> invoke() {
        return invoke();
    }
}
