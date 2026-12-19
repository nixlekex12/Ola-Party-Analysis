package com.yy.hiyo.plugintools.voter.data;

import android.os.SystemClock;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.proto.RoomPluginType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.vote.EVoteMode;
import net.ihago.money.api.vote.EVoteStatWay;
import net.ihago.money.api.vote.EVoteStatus;
import net.ihago.money.api.vote.OptionItem;
import net.ihago.money.api.vote.OptionStatItem;
import net.ihago.money.api.vote.VoteItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class VoterData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private f congfig;

    @Nullable
    private VoteItem info;

    @KvoFieldAnnotation(name = "key_voter_selected")
    private boolean isSelected;

    @KvoFieldAnnotation(name = "key_local_select_ids")
    @NotNull
    private com.yy.base.event.kvo.list.a<Long> localSelects;

    @NotNull
    private final List<com.yy.hiyo.plugintools.voter.data.d> mVoteTextList;

    @NotNull
    private final List<com.yy.hiyo.plugintools.voter.data.e> mVoteUserList;

    @KvoFieldAnnotation(name = "key_max_vote_num")
    private long maxVoteNum;

    @KvoFieldAnnotation(name = "key_online_users")
    @Nullable
    private com.yy.hiyo.plugintools.voter.data.b onLineUserListPage;

    @KvoFieldAnnotation(name = "key_voter_pick_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<Long> pickList;

    @KvoFieldAnnotation(name = "key_voter_status_key")
    @NotNull
    private VoterStatus status;

    @KvoFieldAnnotation(name = "key_voter_list_update")
    private int updateVoterList;

    @KvoFieldAnnotation(name = "key_voter_update")
    private int updateVoterNumber;

    @KvoFieldAnnotation(name = "key_voter_end_time")
    private long voteEndTime;

    @KvoFieldAnnotation(name = "key_voter_joined_update")
    private int voterTotal;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            return kotlin.comparisons.a.d(Long.valueOf(((com.yy.hiyo.plugintools.voter.data.e) r4).g()), Long.valueOf(((com.yy.hiyo.plugintools.voter.data.e) r3).g()));
        }
    }

    @SourceDebugExtension
    public static final class c<T> implements Comparator {
        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            return kotlin.comparisons.a.d(Long.valueOf(((com.yy.hiyo.plugintools.voter.data.d) r4).g()), Long.valueOf(((com.yy.hiyo.plugintools.voter.data.d) r3).g()));
        }
    }

    @SourceDebugExtension
    public static final class d<T> implements Comparator {
        public d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(((OptionItem) r2).num, ((OptionItem) r1).num);
        }
    }

    @SourceDebugExtension
    public static final class e<T> implements Comparator {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(((OptionItem) r2).num, ((OptionItem) r1).num);
        }
    }

    static {
        Companion = new a(null);
    }

    public VoterData() {
        this.mVoteUserList = new ArrayList();
        this.mVoteTextList = new ArrayList();
        this.status = VoterStatus.NONE;
        this.pickList = new com.yy.base.event.kvo.list.a(this, "key_voter_pick_list");
        this.localSelects = new com.yy.base.event.kvo.list.a(this, "key_local_select_ids");
    }

    public final void clear() {
        setVoterTotal(0);
        setOnLineUserListPage(null);
        this.info = null;
        ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).fm(RoomPluginType.RPT_VOTER.getValue());
        setStatus(VoterStatus.CLOSED);
        setVoteEndTime(0);
        this.mVoteUserList.clear();
        this.mVoteTextList.clear();
        setUpdateVoterNumber(0);
        setUpdateVoterList(0);
        setMaxVoteNum(0);
    }

    @Nullable
    public final f getCongfig() {
        return this.congfig;
    }

    @NotNull
    public final String getCurrentVoteId() {
        VoteItem r0 = this.info;
        if (r0 == null) goto L5;
        String r1 = r0.vote_id;
    L6:
        if (r1 != null) goto L9;
        return "";
    L9:
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    @Nullable
    public final VoteItem getInfo() {
        return this.info;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Long> getLocalSelects() {
        return this.localSelects;
    }

    @NotNull
    public final List<com.yy.hiyo.plugintools.voter.data.d> getMVoteTextList() {
        return this.mVoteTextList;
    }

    @NotNull
    public final List<com.yy.hiyo.plugintools.voter.data.e> getMVoteUserList() {
        return this.mVoteUserList;
    }

    public final int getMaxTextOptionSize() {
        f r0 = this.congfig;
        if (r0 != null) goto L7;
        return 5;
    L7:
        return (int) r0.b();
    }

    public final int getMaxUserNumber() {
        f r0 = this.congfig;
        if (r0 != null) goto L7;
        return 50;
    L7:
        return (int) r0.a();
    }

    public final long getMaxVoteNum() {
        return this.maxVoteNum;
    }

    public final int getMinVoteTimeLen() {
        f r0 = this.congfig;
        if (r0 != null) goto L7;
        return 30;
    L7:
        return (int) r0.c();
    }

    @Nullable
    public final com.yy.hiyo.plugintools.voter.data.b getOnLineUserListPage() {
        return this.onLineUserListPage;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Long> getPickList() {
        return this.pickList;
    }

    @NotNull
    public final VoterStatus getStatus() {
        return this.status;
    }

    public final int getUpdateVoterList() {
        return this.updateVoterList;
    }

    public final int getUpdateVoterNumber() {
        return this.updateVoterNumber;
    }

    public final long getVoteEndTime() {
        return this.voteEndTime;
    }

    @NotNull
    public final List<com.yy.hiyo.plugintools.voter.data.c> getVoteOptionList() {
        if (getVoterMode() != EVoteMode.MODE_USER.getValue()) goto L6;
        return this.mVoteUserList;
    L6:
        if (getVoterMode() != EVoteMode.MODE_TEXT.getValue()) goto L9;
        return this.mVoteTextList;
    L9:
        return r.m();
    }

    public final int getVoteStatWay() {
        VoteItem r0 = this.info;
        if (r0 == null) goto L5;
        Integer r1 = r0.stat_way;
    L6:
        if (r1 != null) goto L9;
        return EVoteStatWay.STAT_NONE.getValue();
    L9:
        return r1.intValue();
    L5:
        r1 = null;
        goto L6
    }

    public final int getVoterMode() {
        VoteItem r0 = this.info;
        if (r0 == null) goto L5;
        Integer r1 = r0.mode;
    L6:
        if (r1 != null) goto L9;
        return EVoteMode.MODE_NONE.getValue();
    L9:
        return r1.intValue();
    L5:
        r1 = null;
        goto L6
    }

    public final int getVoterTotal() {
        return this.voterTotal;
    }

    public final boolean isCristalTypeEnable() {
        f r0 = this.congfig;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.e();
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final boolean isSupportMulti() {
        VoteItem r0 = this.info;
        if (r0 == null) goto L5;
        Boolean r1 = r0.multi;
    L6:
        if (r1 != null) goto L9;
        return false;
    L9:
        return r1.booleanValue();
    L5:
        r1 = null;
        goto L6
    }

    public final boolean isVoterVisible() {
        VoterStatus r0 = this.status;
        if (r0 != VoterStatus.VOTING) goto L5;
    L8:
        return true;
    L5:
        if (r0 == VoterStatus.END) goto L8;
        return false;
    }

    public final void setConfig(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        this.congfig = r2;
    }

    public final void setCongfig(@Nullable f r1) {
        this.congfig = r1;
    }

    public final void setInfo(@Nullable VoteItem r1) {
        this.info = r1;
    }

    public final void setLocalSelects(@NotNull com.yy.base.event.kvo.list.a<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.localSelects = r2;
    }

    public final void setMaxVoteNum(long r1) {
        setValue("key_max_vote_num", Long.valueOf(r1));
    }

    public final void setOnLineUserListPage(@Nullable com.yy.hiyo.plugintools.voter.data.b r2) {
        setValue("key_online_users", r2);
    }

    public final void setPickList(@NotNull com.yy.base.event.kvo.list.a<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.pickList = r2;
    }

    public final void setSelected(boolean r2) {
        setValue("key_voter_selected", Boolean.valueOf(r2));
    }

    public final void setStatus(@NotNull VoterStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_voter_status_key", r2);
    }

    public final void setUpdateVoterList(int r2) {
        setValue("key_voter_list_update", Integer.valueOf(r2));
    }

    public final void setUpdateVoterNumber(int r2) {
        setValue("key_voter_update", Integer.valueOf(r2));
    }

    public final void setVoteEndTime(long r1) {
        setValue("key_voter_end_time", Long.valueOf(r1));
    }

    public final void setVoterTotal(int r2) {
        setValue("key_voter_joined_update", Integer.valueOf(r2));
    }

    public final void sortVoteList() {
        List<com.yy.hiyo.plugintools.voter.data.e> r0 = this.mVoteUserList;
        if (r0.size() <= 1) goto L5;
        r.z(r0, new b());
    L5:
        Iterator<T> r1 = this.mVoteUserList.iterator();
        int r2 = 0;
        int r3 = 0;
    L7:
        if (r1.hasNext() == false) goto L9;
        ((com.yy.hiyo.plugintools.voter.data.e) r1.next()).d(r3);
        r3 = r3 + 1;
        goto L7
    L9:
        List<com.yy.hiyo.plugintools.voter.data.d> r4 = this.mVoteTextList;
        if (r4.size() <= 1) goto L12;
        r.z(r4, new c());
    L12:
        Iterator<T> r5 = this.mVoteTextList.iterator();
    L14:
        if (r5.hasNext() == false) goto L16;
        ((com.yy.hiyo.plugintools.voter.data.d) r5.next()).d(r2);
        r2 = r2 + 1;
        goto L14
    L16:
        setUpdateVoterList(this.updateVoterList + 1);
    }

    public final void updateInfo(@NotNull VoteItem r7) {
        Intrinsics.checkNotNullParameter(r7, "info");
        this.info = r7;
        Integer r1 = r7.status;
        int r2 = EVoteStatus.STATUS_VOTE.getValue();
        if (r1 != null) goto L6;
    L8:
        int r3 = EVoteStatus.STATUS_END.getValue();
        if (r1 != null) goto L12;
    L14:
        ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).fm(RoomPluginType.RPT_VOTER.getValue());
        VoterStatus r0 = VoterStatus.CLOSED;
    L15:
        setStatus(r0);
        long r4 = 0;
        if (this.status != VoterStatus.VOTING) goto L20;
        Long r5 = r7.left_ts;
        Intrinsics.checkNotNullExpressionValue(r5, "info.left_ts");
        if (r5.longValue() <= 0) goto L20;
        long r6 = SystemClock.elapsedRealtime();
        r4 = (r7.left_ts.longValue() * ((long) 1000)) + r6;
    L20:
        setVoteEndTime(r4);
        setVoterTotal((int) r7.num.longValue());
        updateVoteOptionList();
        return;
    L12:
        if (r1.intValue() != r3) goto L14;
        ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).iG(RoomPluginType.RPT_VOTER.getValue());
        r0 = VoterStatus.END;
        goto L15
    L6:
        if (r1.intValue() != r2) goto L8;
        ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).iG(RoomPluginType.RPT_VOTER.getValue());
        r0 = VoterStatus.VOTING;
        goto L15
    }

    public final void updateMaxVote(@NotNull OptionItem r7) {
        Intrinsics.checkNotNullParameter(r7, "item");
        long r0 = this.maxVoteNum;
        Long r2 = r7.num;
        Intrinsics.checkNotNullExpressionValue(r2, "item.num");
        if (r0 >= r2.longValue()) goto L6;
        Long r8 = r7.num;
        Intrinsics.checkNotNullExpressionValue(r8, "item.num");
        setMaxVoteNum(r8.longValue());
        return;
    }

    public final void updateMaxVote(@NotNull OptionStatItem r7) {
        Intrinsics.checkNotNullParameter(r7, "item");
        long r0 = this.maxVoteNum;
        Long r2 = r7.num;
        Intrinsics.checkNotNullExpressionValue(r2, "item.num");
        if (r0 >= r2.longValue()) goto L6;
        Long r8 = r7.num;
        Intrinsics.checkNotNullExpressionValue(r8, "item.num");
        setMaxVoteNum(r8.longValue());
        return;
    }

    public final void updateOptionStat(@NotNull List<OptionStatItem> r8) {
        Intrinsics.checkNotNullParameter(r8, "items");
        if (r8.isEmpty() == false) goto L6;
        return;
    L6:
        if (getVoterMode() != EVoteMode.MODE_USER.getValue()) goto L26;
        Iterator<T> r9 = r8.iterator();
    L9:
        if (r9.hasNext() == false) goto L24;
        OptionStatItem r0 = (OptionStatItem) r9.next();
        Iterator<T> r1 = this.mVoteUserList.iterator();
    L12:
        if (r1.hasNext() == false) goto L16;
        Object r4 = r1.next();
        if (Intrinsics.c(((com.yy.hiyo.plugintools.voter.data.e) r4).f().id, r0.id) == false) goto L12;
    L17:
        com.yy.hiyo.plugintools.voter.data.e r5 = (com.yy.hiyo.plugintools.voter.data.e) r4;
        if (r5 == null) goto L21;
        Long r2 = r0.num;
        Intrinsics.checkNotNullExpressionValue(r2, "item.num");
        r5.h(r2.longValue());
    L21:
        if (r5 == null) goto L23;
        Long r3 = r0.num;
        Intrinsics.checkNotNullExpressionValue(r3, "item.num");
        r5.e(r3.longValue());
    L23:
        updateMaxVote(r0);
        goto L9
    L16:
        r4 = null;
    L24:
        setUpdateVoterNumber(this.updateVoterNumber + 1);
        return;
    L26:
        if (getVoterMode() != EVoteMode.MODE_TEXT.getValue()) goto L57;
        Iterator<T> r10 = r8.iterator();
    L29:
        if (r10.hasNext() == false) goto L24;
        OptionStatItem r6 = (OptionStatItem) r10.next();
        Iterator<T> r7 = this.mVoteTextList.iterator();
    L32:
        if (r7.hasNext() == false) goto L36;
        Object r11 = r7.next();
        if (Intrinsics.c(((com.yy.hiyo.plugintools.voter.data.d) r11).f().id, r6.id) == false) goto L32;
    L37:
        com.yy.hiyo.plugintools.voter.data.d r12 = (com.yy.hiyo.plugintools.voter.data.d) r11;
        if (r12 == null) goto L41;
        Long r13 = r6.num;
        Intrinsics.checkNotNullExpressionValue(r13, "item.num");
        r12.h(r13.longValue());
    L41:
        if (r12 == null) goto L43;
        Long r14 = r6.num;
        Intrinsics.checkNotNullExpressionValue(r14, "item.num");
        r12.e(r14.longValue());
    L43:
        updateMaxVote(r6);
        goto L29
    L36:
        r11 = null;
        goto L37
    }

    public final void updatePickList(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.pickList.clear();
        this.pickList.addAll(r2);
    }

    public final void updateVoteOptionList() {
        this.mVoteUserList.clear();
        this.mVoteTextList.clear();
        setMaxVoteNum(0);
        int r4 = 0;
        if (getVoterMode() != EVoteMode.MODE_USER.getValue()) goto L19;
        ArrayList r0 = new ArrayList();
        VoteItem r1 = this.info;
        if (r1 == null) goto L10;
        List<OptionItem> r2 = r1.option_list;
        if (r2 == null) goto L10;
        r0.addAll(r2);
    L10:
        if (this.status == VoterStatus.END) goto L12;
    L14:
        Iterator r3 = r0.iterator();
    L16:
        if (r3.hasNext() == false) goto L34;
        OptionItem r5 = (OptionItem) r3.next();
        Long r6 = r5.num;
        Intrinsics.checkNotNullExpressionValue(r6, "it.num");
        com.yy.hiyo.plugintools.voter.data.e r7 = new com.yy.hiyo.plugintools.voter.data.e(r5, r6.longValue());
        r7.d(r4);
        this.mVoteUserList.add(r7);
        r4 = r4 + 1;
        updateMaxVote(r5);
    L34:
        setUpdateVoterList(this.updateVoterList + 1);
        setUpdateVoterNumber(this.updateVoterNumber + 1);
        return;
    L12:
        if (r0.size() <= 1) goto L14;
        r.z(r0, new d());
        goto L14
    L19:
        if (getVoterMode() != EVoteMode.MODE_TEXT.getValue()) goto L34;
        ArrayList r8 = new ArrayList();
        VoteItem r9 = this.info;
        if (r9 == null) goto L26;
        List<OptionItem> r10 = r9.option_list;
        if (r10 == null) goto L26;
        r8.addAll(r10);
    L26:
        if (this.status == VoterStatus.END) goto L28;
    L30:
        Iterator r11 = r8.iterator();
    L32:
        if (r11.hasNext() == false) goto L34;
        OptionItem r12 = (OptionItem) r11.next();
        Long r13 = r12.num;
        Intrinsics.checkNotNullExpressionValue(r13, "it.num");
        com.yy.hiyo.plugintools.voter.data.d r14 = new com.yy.hiyo.plugintools.voter.data.d(r12, r13.longValue());
        r14.d(r4);
        this.mVoteTextList.add(r14);
        r4 = r4 + 1;
        updateMaxVote(r12);
        goto L32
    L28:
        if (r8.size() <= 1) goto L30;
        r.z(r8, new e());
        goto L30
    }
}
