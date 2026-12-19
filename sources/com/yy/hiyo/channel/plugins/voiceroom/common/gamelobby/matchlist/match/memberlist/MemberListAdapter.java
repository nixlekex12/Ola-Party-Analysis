package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.match.memberlist;

import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.teamBattle.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MemberListAdapter extends MultipleItemRvAdapter<UserInfo, BaseViewHolder> {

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

    public MemberListAdapter(@NotNull List<UserInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "members");
        super(r2);
        finishInitialize();
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public /* bridge */ /* synthetic */ int getViewType(UserInfo r1) {
        return r(r1);
    }

    protected int r(@Nullable UserInfo r6) {
        if (r6 == null) goto L9;
        Long r7 = r6.uid;
        Intrinsics.checkNotNullExpressionValue(r7, "it.uid");
        if (r7.longValue() >= 0) goto L10;
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L10:
        return 100;
    L9:
        return 100;
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        this.mProviderDelegate.registerProvider(new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.match.memberlist.a());
        this.mProviderDelegate.registerProvider(new b());
    }
}
