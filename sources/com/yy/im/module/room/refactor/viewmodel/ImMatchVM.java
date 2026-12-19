package com.yy.im.module.room.refactor.viewmodel;

import com.yy.im.chatim.IMViewModel;
import ikxd.msg.MsgTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImMatchVM extends IMViewModel {

    @NotNull
    public static final a g = null;

    @NotNull
    private final List<com.yy.appbase.common.c> f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public ImMatchVM() {
        this.f = new ArrayList();
    }

    public final boolean bf(@Nullable List<Integer> r5) {
        boolean r0 = false;
        if (r5 == null) goto L24;
        Iterator<T> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L24;
        int r1 = ((Number) r6.next()).intValue();
        if (r1 == MsgTag.kMsgTagTodayMatch.getValue()) goto L9;
        if (r1 == MsgTag.kMsgTagNearbyMatch.getValue()) goto L13;
        if (r1 == MsgTag.kMsgTagSoulMatch.getValue()) goto L17;
        if (r1 == MsgTag.kMsgTagMessageBottle.getValue()) goto L20;
        if (r1 != MsgTag.kMsgTagMaskMatch.getValue()) goto L6;
        com.yy.im.chatim.data.a r2 = getMvpContext().Q();
        int r3 = 5;
    L14:
        r2.U(r3);
    L10:
        r0 = true;
        goto L6
    L20:
        r2 = getMvpContext().Q();
        r3 = 4;
        goto L14
    L17:
        r2 = getMvpContext().Q();
        r3 = 3;
        goto L14
    L13:
        r2 = getMvpContext().Q();
        r3 = 2;
        goto L14
    L9:
        getMvpContext().Q().U(1);
    L24:
        return r0;
    }
}
