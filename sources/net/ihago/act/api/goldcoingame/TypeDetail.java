package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TypeDetail extends AndroidMessage<TypeDetail, Builder> {
    public static final ProtoAdapter<TypeDetail> ADAPTER = null;
    public static final Parcelable.Creator<TypeDetail> CREATOR = null;
    public static final Integer DEFAULT_DENOMINATION = null;
    public static final String DEFAULT_DENOMINATION_CODE = "";
    public static final Long DEFAULT_FRAME_ID = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_REDEEMCODE_REMAIN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer denomination;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String denomination_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long frame_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String redeemcode_remain;

    public static final class Builder extends Message.Builder<TypeDetail, Builder> {
        public int denomination;
        public String denomination_code;
        public long frame_id;
        public String game_id;
        public String jump_url;
        public String redeemcode_remain;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TypeDetail build() {
            return new TypeDetail(this.jump_url, Integer.valueOf(this.denomination), this.denomination_code, this.game_id, Long.valueOf(this.frame_id), this.redeemcode_remain, super.buildUnknownFields());
        }

        public Builder denomination(Integer r1) {
            this.denomination = r1.intValue();
            return this;
        }

        public Builder denomination_code(String r1) {
            this.denomination_code = r1;
            return this;
        }

        public Builder frame_id(Long r3) {
            this.frame_id = r3.longValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder redeemcode_remain(String r1) {
            this.redeemcode_remain = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TypeDetail> r0 = ProtoAdapter.newMessageAdapter(TypeDetail.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DENOMINATION = 0;
        DEFAULT_FRAME_ID = 0L;
    }

    public TypeDetail(String r9, Integer r10, String r11, String r12, Long r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public TypeDetail(String r2, Integer r3, String r4, String r5, Long r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.jump_url = r2;
        this.denomination = r3;
        this.denomination_code = r4;
        this.game_id = r5;
        this.frame_id = r6;
        this.redeemcode_remain = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TypeDetail) == true) goto L8;
        return false;
    L8:
        TypeDetail r6 = (TypeDetail) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L23;
        if (Internal.equals(this.denomination, r6.denomination) == false) goto L23;
        if (Internal.equals(this.denomination_code, r6.denomination_code) == false) goto L23;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L23;
        if (Internal.equals(this.frame_id, r6.frame_id) == false) goto L23;
        if (Internal.equals(this.redeemcode_remain, r6.redeemcode_remain) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.jump_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.denomination;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.denomination_code;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.game_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.frame_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.redeemcode_remain;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.jump_url = this.jump_url;
        r0.denomination = this.denomination.intValue();
        r0.denomination_code = this.denomination_code;
        r0.game_id = this.game_id;
        r0.frame_id = this.frame_id.longValue();
        r0.redeemcode_remain = this.redeemcode_remain;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
