package com.yy.hiyo.wallet.base.ai.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class AiCimModuleInfo extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private AiDetail aiDetail;

    @NotNull
    private ChatStat chatStat;

    @KvoFieldAnnotation(name = "kvo_ai_cim_bonus")
    private long newUserPackId;

    @KvoFieldAnnotation(name = "kvo_ai_cim_pack_list")
    @Nullable
    private List<AiCimPackItemInfo> packList;
    private int selectId;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public AiCimModuleInfo() {
        this.chatStat = new ChatStat();
        this.aiDetail = new AiDetail();
        this.selectId = -1;
    }

    public final void cleanCache() {
        this.aiDetail.clear();
        setPackList(null);
        this.selectId = -1;
        setNewUserPackId(0);
        this.chatStat.clear();
    }

    @NotNull
    public final AiDetail getAiDetail() {
        return this.aiDetail;
    }

    @NotNull
    public final ChatStat getChatStat() {
        return this.chatStat;
    }

    public final long getNewUserPackId() {
        return this.newUserPackId;
    }

    @Nullable
    public final List<AiCimPackItemInfo> getPackList() {
        return this.packList;
    }

    public final int getSelectId() {
        return this.selectId;
    }

    public final void setAiDetail(@NotNull AiDetail r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.aiDetail = r2;
    }

    public final void setChatStat(@NotNull ChatStat r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.chatStat = r2;
    }

    public final void setNewUserPackId(long r1) {
        setValue("kvo_ai_cim_bonus", Long.valueOf(r1));
    }

    public final void setPackList(@Nullable List<AiCimPackItemInfo> r2) {
        setValue("kvo_ai_cim_pack_list", r2);
    }

    public final void setSelectId(int r1) {
        this.selectId = r1;
    }

    @NotNull
    public String toString() {
        return "chatStat " + this.chatStat + ", aiDetail " + this.aiDetail + " newUserPackId :" + this.newUserPackId + ", selectId " + this.selectId;
    }
}
