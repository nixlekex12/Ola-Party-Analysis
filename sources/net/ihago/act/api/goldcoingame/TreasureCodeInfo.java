package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TreasureCodeInfo extends AndroidMessage<TreasureCodeInfo, Builder> {
    public static final ProtoAdapter<TreasureCodeInfo> ADAPTER = null;
    public static final Parcelable.Creator<TreasureCodeInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Long DEFAULT_IS_USED = null;
    public static final String DEFAULT_TREASURE_CODES = "";
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long is_used;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String treasure_codes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long update_time;

    public static final class Builder extends Message.Builder<TreasureCodeInfo, Builder> {
        public String avatar;
        public long is_used;
        public String treasure_codes;
        public long uid;
        public long update_time;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TreasureCodeInfo build() {
            return new TreasureCodeInfo(Long.valueOf(this.uid), this.avatar, this.treasure_codes, Long.valueOf(this.is_used), Long.valueOf(this.update_time), super.buildUnknownFields());
        }

        public Builder is_used(Long r3) {
            this.is_used = r3.longValue();
            return this;
        }

        public Builder treasure_codes(String r1) {
            this.treasure_codes = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TreasureCodeInfo> r0 = ProtoAdapter.newMessageAdapter(TreasureCodeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_IS_USED = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public TreasureCodeInfo(Long r8, String r9, String r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public TreasureCodeInfo(Long r2, String r3, String r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.avatar = r3;
        this.treasure_codes = r4;
        this.is_used = r5;
        this.update_time = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TreasureCodeInfo) == true) goto L8;
        return false;
    L8:
        TreasureCodeInfo r6 = (TreasureCodeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L21;
        if (Internal.equals(this.treasure_codes, r6.treasure_codes) == false) goto L21;
        if (Internal.equals(this.is_used, r6.is_used) == false) goto L21;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.avatar;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.treasure_codes;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.is_used;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.update_time;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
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
        r0.uid = this.uid.longValue();
        r0.avatar = this.avatar;
        r0.treasure_codes = this.treasure_codes;
        r0.is_used = this.is_used.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
