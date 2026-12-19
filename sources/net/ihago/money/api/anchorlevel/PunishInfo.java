package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PunishInfo extends AndroidMessage<PunishInfo, Builder> {
    public static final ProtoAdapter<PunishInfo> ADAPTER = null;
    public static final Parcelable.Creator<PunishInfo> CREATOR = null;
    public static final Long DEFAULT_PUNISH_BEGIN_TIME = null;
    public static final Long DEFAULT_PUNISH_END_TIME = null;
    public static final String DEFAULT_PUNISH_TIPS = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long punish_begin_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long punish_end_time;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.SubLevelConfig#ADAPTER", tag = 1)
    public final SubLevelConfig punish_level_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String punish_tips;

    public static final class Builder extends Message.Builder<PunishInfo, Builder> {
        public long punish_begin_time;
        public long punish_end_time;
        public SubLevelConfig punish_level_info;
        public String punish_tips;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PunishInfo build() {
            return new PunishInfo(this.punish_level_info, this.punish_tips, Long.valueOf(this.punish_begin_time), Long.valueOf(this.punish_end_time), super.buildUnknownFields());
        }

        public Builder punish_begin_time(Long r3) {
            this.punish_begin_time = r3.longValue();
            return this;
        }

        public Builder punish_end_time(Long r3) {
            this.punish_end_time = r3.longValue();
            return this;
        }

        public Builder punish_level_info(SubLevelConfig r1) {
            this.punish_level_info = r1;
            return this;
        }

        public Builder punish_tips(String r1) {
            this.punish_tips = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PunishInfo> r0 = ProtoAdapter.newMessageAdapter(PunishInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PUNISH_BEGIN_TIME = 0L;
        DEFAULT_PUNISH_END_TIME = 0L;
    }

    public PunishInfo(SubLevelConfig r7, String r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PunishInfo(SubLevelConfig r2, String r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.punish_level_info = r2;
        this.punish_tips = r3;
        this.punish_begin_time = r4;
        this.punish_end_time = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PunishInfo) == true) goto L8;
        return false;
    L8:
        PunishInfo r6 = (PunishInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.punish_level_info, r6.punish_level_info) == false) goto L19;
        if (Internal.equals(this.punish_tips, r6.punish_tips) == false) goto L19;
        if (Internal.equals(this.punish_begin_time, r6.punish_begin_time) == false) goto L19;
        if (Internal.equals(this.punish_end_time, r6.punish_end_time) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        SubLevelConfig r2 = this.punish_level_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.punish_tips;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.punish_begin_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.punish_end_time;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.punish_level_info = this.punish_level_info;
        r0.punish_tips = this.punish_tips;
        r0.punish_begin_time = this.punish_begin_time.longValue();
        r0.punish_end_time = this.punish_end_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
