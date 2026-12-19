package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetShowAnchorCurrentLiveCharmRes extends AndroidMessage<GetShowAnchorCurrentLiveCharmRes, Builder> {
    public static final ProtoAdapter<GetShowAnchorCurrentLiveCharmRes> ADAPTER = null;
    public static final Parcelable.Creator<GetShowAnchorCurrentLiveCharmRes> CREATOR = null;
    public static final Long DEFAULT_ANCHOR_LIVE_BEANS = null;
    public static final Long DEFAULT_ANCHOR_PARTY_BEANS = null;
    public static final Long DEFAULT_ANCHOR_TOTAL_BEANS = null;
    public static final Long DEFAULT_AUDIO_BEANS = null;
    public static final Long DEFAULT_CHARM = null;
    public static final Long DEFAULT_TODAY_TOTAL_BEANS = null;
    public static final Long DEFAULT_TOTAL_BEANS = null;
    public static final Long DEFAULT_TOTAL_CHARM = null;
    public static final Long DEFAULT_VIDEO_BEANS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long anchor_live_beans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long anchor_party_beans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long anchor_total_beans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long audio_beans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long charm;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long today_total_beans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long total_beans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long total_charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long video_beans;

    public static final class Builder extends Message.Builder<GetShowAnchorCurrentLiveCharmRes, Builder> {
        public long anchor_live_beans;
        public long anchor_party_beans;
        public long anchor_total_beans;
        public long audio_beans;
        public long charm;
        public Result result;
        public long today_total_beans;
        public long total_beans;
        public long total_charm;
        public long video_beans;

        public Builder() {
        }

        public Builder anchor_live_beans(Long r3) {
            this.anchor_live_beans = r3.longValue();
            return this;
        }

        public Builder anchor_party_beans(Long r3) {
            this.anchor_party_beans = r3.longValue();
            return this;
        }

        public Builder anchor_total_beans(Long r3) {
            this.anchor_total_beans = r3.longValue();
            return this;
        }

        public Builder audio_beans(Long r3) {
            this.audio_beans = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetShowAnchorCurrentLiveCharmRes build() {
            return new GetShowAnchorCurrentLiveCharmRes(this.result, Long.valueOf(this.total_charm), Long.valueOf(this.charm), Long.valueOf(this.total_beans), Long.valueOf(this.audio_beans), Long.valueOf(this.video_beans), Long.valueOf(this.today_total_beans), Long.valueOf(this.anchor_live_beans), Long.valueOf(this.anchor_party_beans), Long.valueOf(this.anchor_total_beans), super.buildUnknownFields());
        }

        public Builder charm(Long r3) {
            this.charm = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder today_total_beans(Long r3) {
            this.today_total_beans = r3.longValue();
            return this;
        }

        public Builder total_beans(Long r3) {
            this.total_beans = r3.longValue();
            return this;
        }

        public Builder total_charm(Long r3) {
            this.total_charm = r3.longValue();
            return this;
        }

        public Builder video_beans(Long r3) {
            this.video_beans = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetShowAnchorCurrentLiveCharmRes> r0 = ProtoAdapter.newMessageAdapter(GetShowAnchorCurrentLiveCharmRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL_CHARM = 0L;
        DEFAULT_CHARM = 0L;
        DEFAULT_TOTAL_BEANS = 0L;
        DEFAULT_AUDIO_BEANS = 0L;
        DEFAULT_VIDEO_BEANS = 0L;
        DEFAULT_TODAY_TOTAL_BEANS = 0L;
        DEFAULT_ANCHOR_LIVE_BEANS = 0L;
        DEFAULT_ANCHOR_PARTY_BEANS = 0L;
        DEFAULT_ANCHOR_TOTAL_BEANS = 0L;
    }

    public GetShowAnchorCurrentLiveCharmRes(Result r13, Long r14, Long r15, Long r16, Long r17, Long r18, Long r19, Long r20, Long r21, Long r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public GetShowAnchorCurrentLiveCharmRes(Result r2, Long r3, Long r4, Long r5, Long r6, Long r7, Long r8, Long r9, Long r10, Long r11, ByteString r12) {
        super(ADAPTER, r12);
        this.result = r2;
        this.total_charm = r3;
        this.charm = r4;
        this.total_beans = r5;
        this.audio_beans = r6;
        this.video_beans = r7;
        this.today_total_beans = r8;
        this.anchor_live_beans = r9;
        this.anchor_party_beans = r10;
        this.anchor_total_beans = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetShowAnchorCurrentLiveCharmRes) == true) goto L8;
        return false;
    L8:
        GetShowAnchorCurrentLiveCharmRes r6 = (GetShowAnchorCurrentLiveCharmRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L31;
        if (Internal.equals(this.total_charm, r6.total_charm) == false) goto L31;
        if (Internal.equals(this.charm, r6.charm) == false) goto L31;
        if (Internal.equals(this.total_beans, r6.total_beans) == false) goto L31;
        if (Internal.equals(this.audio_beans, r6.audio_beans) == false) goto L31;
        if (Internal.equals(this.video_beans, r6.video_beans) == false) goto L31;
        if (Internal.equals(this.today_total_beans, r6.today_total_beans) == false) goto L31;
        if (Internal.equals(this.anchor_live_beans, r6.anchor_live_beans) == false) goto L31;
        if (Internal.equals(this.anchor_party_beans, r6.anchor_party_beans) == false) goto L31;
        if (Internal.equals(this.anchor_total_beans, r6.anchor_total_beans) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.total_charm;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.charm;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.total_beans;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.audio_beans;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.video_beans;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.today_total_beans;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.anchor_live_beans;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.anchor_party_beans;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.anchor_total_beans;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L45:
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
        r0.total_charm = this.total_charm.longValue();
        r0.charm = this.charm.longValue();
        r0.total_beans = this.total_beans.longValue();
        r0.audio_beans = this.audio_beans.longValue();
        r0.video_beans = this.video_beans.longValue();
        r0.today_total_beans = this.today_total_beans.longValue();
        r0.anchor_live_beans = this.anchor_live_beans.longValue();
        r0.anchor_party_beans = this.anchor_party_beans.longValue();
        r0.anchor_total_beans = this.anchor_total_beans.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
