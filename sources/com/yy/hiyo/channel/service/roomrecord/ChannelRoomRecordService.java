package com.yy.hiyo.channel.service.roomrecord;

import com.yy.appbase.common.e;
import com.yy.hiyo.channel.module.recommend.base.j;
import com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model.f;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelRoomRecordService implements j {

    @NotNull
    private final kotlin.j a;

    public static final class a implements e<Integer> {
        final /* synthetic */ e<Boolean> a;

        a(e<Boolean> r1) {
            this.a = r1;
        }

        public void a(@Nullable Integer r2) {
            if (r2 != null) goto L4;
        L6:
            e<Boolean> r3 = this.a;
            Boolean r0 = Boolean.FALSE;
        L7:
            r3.onResult(r0);
            return;
        L4:
            if (r2.intValue() <= 0) goto L6;
            r3 = this.a;
            r0 = Boolean.TRUE;
            goto L7
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(Integer r1) {
            a(r1);
        }
    }

    public ChannelRoomRecordService() {
        this.a = k.a(LazyThreadSafetyMode.NONE, ChannelRoomRecordService$historyRepository$2.INSTANCE);
    }

    private final f b() {
        return (f) this.a.getValue();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.j
    public void Y6(@NotNull e<Boolean> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        b().o(new a(r3));
    }
}
