package net.ihago.space.ktv.popularity;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserPopDetailPageRes extends AndroidMessage<GetUserPopDetailPageRes, Builder> {
    public static final ProtoAdapter<GetUserPopDetailPageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserPopDetailPageRes> CREATOR = null;
    public static final Integer DEFAULT_DAILY_RANK_NUM = null;
    public static final String DEFAULT_IMAGE = "";
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_TOTAL_POP_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer daily_rank_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String image;

    @WireField(adapter = "net.ihago.space.ktv.popularity.PolLevelConfig#ADAPTER", label = WireField.Label.REPEATED, tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final List<PolLevelConfig> level_score_configs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String nick;

    @WireField(adapter = "net.ihago.space.ktv.popularity.PopStageThemePreviewPane#ADAPTER", label = WireField.Label.REPEATED, tag = 30)
    public final List<PopStageThemePreviewPane> panels;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long total_pop_score;

    public static final class Builder extends Message.Builder<GetUserPopDetailPageRes, Builder> {
        public int daily_rank_num;
        public String image;
        public List<PolLevelConfig> level_score_configs;
        public String nick;
        public List<PopStageThemePreviewPane> panels;
        public Result result;
        public long total_pop_score;

        public Builder() {
            this.level_score_configs = Internal.newMutableList();
            this.panels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserPopDetailPageRes build() {
            return new GetUserPopDetailPageRes(this.result, this.image, this.nick, Long.valueOf(this.total_pop_score), Integer.valueOf(this.daily_rank_num), this.level_score_configs, this.panels, super.buildUnknownFields());
        }

        public Builder daily_rank_num(Integer r1) {
            this.daily_rank_num = r1.intValue();
            return this;
        }

        public Builder image(String r1) {
            this.image = r1;
            return this;
        }

        public Builder level_score_configs(List<PolLevelConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.level_score_configs = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder panels(List<PopStageThemePreviewPane> r1) {
            Internal.checkElementsNotNull(r1);
            this.panels = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder total_pop_score(Long r3) {
            this.total_pop_score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserPopDetailPageRes> r0 = ProtoAdapter.newMessageAdapter(GetUserPopDetailPageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL_POP_SCORE = 0L;
        DEFAULT_DAILY_RANK_NUM = 0;
    }

    public GetUserPopDetailPageRes(Result r10, String r11, String r12, Long r13, Integer r14, List<PolLevelConfig> r15, List<PopStageThemePreviewPane> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetUserPopDetailPageRes(Result r2, String r3, String r4, Long r5, Integer r6, List<PolLevelConfig> r7, List<PopStageThemePreviewPane> r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.image = r3;
        this.nick = r4;
        this.total_pop_score = r5;
        this.daily_rank_num = r6;
        this.level_score_configs = Internal.immutableCopyOf("level_score_configs", r7);
        this.panels = Internal.immutableCopyOf("panels", r8);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserPopDetailPageRes) == true) goto L8;
        return false;
    L8:
        GetUserPopDetailPageRes r6 = (GetUserPopDetailPageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.image, r6.image) == false) goto L25;
        if (Internal.equals(this.nick, r6.nick) == false) goto L25;
        if (Internal.equals(this.total_pop_score, r6.total_pop_score) == false) goto L25;
        if (Internal.equals(this.daily_rank_num, r6.daily_rank_num) == false) goto L25;
        if (this.level_score_configs.equals(r6.level_score_configs) == false) goto L25;
        if (this.panels.equals(r6.panels) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.image;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.nick;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.total_pop_score;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.daily_rank_num;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((((r14 + r3) * 37) + this.level_score_configs.hashCode()) * 37) + this.panels.hashCode();
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.image = this.image;
        r0.nick = this.nick;
        r0.total_pop_score = this.total_pop_score.longValue();
        r0.daily_rank_num = this.daily_rank_num.intValue();
        r0.level_score_configs = Internal.copyOf(this.level_score_configs);
        r0.panels = Internal.copyOf(this.panels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
