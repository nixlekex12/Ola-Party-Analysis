package com.yy.hiyo.channel.service.request.listentogether;

import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.room.api.rrec.GetSongChannelsReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ListenTogetherRequestManager extends com.yy.hiyo.channel.base.a {

    @NotNull
    public static final a b = null;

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

    public ListenTogetherRequestManager() {
    }

    public final void p(int r3, @Nullable final l.g r4) {
        GetSongChannelsReq.Builder r0 = new GetSongChannelsReq.Builder();
        r0.limit(Integer.valueOf(r3)).offset(0);
        r.o().M(r0.build(), new ListenTogetherRequestManager$getSongChannels$1(r4));
    }
}
