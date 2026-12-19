package net.ihago.money.api.usercard;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class VipBrand extends AndroidMessage<VipBrand, Builder> {
    public static final ProtoAdapter<VipBrand> ADAPTER = null;
    public static final Parcelable.Creator<VipBrand> CREATOR = null;
    public static final String DEFAULT_AUTH_DATA = "";
    public static final Integer DEFAULT_CURR_LEVEL = null;
    public static final Boolean DEFAULT_IS_FROZEN = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String auth_data;

    @WireField(adapter = "net.ihago.money.api.usercard.SimpleCardInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<SimpleCardInfo> cards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer curr_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_frozen;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<VipBrand, Builder> {
        public String auth_data;
        public List<SimpleCardInfo> cards;
        public int curr_level;
        public boolean is_frozen;
        public long uid;

        public Builder() {
            this.cards = Internal.newMutableList();
        }

        public Builder auth_data(String r1) {
            this.auth_data = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public VipBrand build() {
            return new VipBrand(Long.valueOf(this.uid), Integer.valueOf(this.curr_level), Boolean.valueOf(this.is_frozen), this.cards, this.auth_data, super.buildUnknownFields());
        }

        public Builder cards(List<SimpleCardInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.cards = r1;
            return this;
        }

        public Builder curr_level(Integer r1) {
            this.curr_level = r1.intValue();
            return this;
        }

        public Builder is_frozen(Boolean r1) {
            this.is_frozen = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<VipBrand> r0 = ProtoAdapter.newMessageAdapter(VipBrand.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_CURR_LEVEL = 0;
        DEFAULT_IS_FROZEN = Boolean.FALSE;
    }

    public VipBrand(Long r8, Integer r9, Boolean r10, List<SimpleCardInfo> r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public VipBrand(Long r2, Integer r3, Boolean r4, List<SimpleCardInfo> r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.curr_level = r3;
        this.is_frozen = r4;
        this.cards = Internal.immutableCopyOf("cards", r5);
        this.auth_data = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof VipBrand) == true) goto L8;
        return false;
    L8:
        VipBrand r6 = (VipBrand) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.curr_level, r6.curr_level) == false) goto L21;
        if (Internal.equals(this.is_frozen, r6.is_frozen) == false) goto L21;
        if (this.cards.equals(r6.cards) == false) goto L21;
        if (Internal.equals(this.auth_data, r6.auth_data) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.curr_level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_frozen;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.cards.hashCode()) * 37;
        String r12 = this.auth_data;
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
        r0.uid = this.uid.longValue();
        r0.curr_level = this.curr_level.intValue();
        r0.is_frozen = this.is_frozen.booleanValue();
        r0.cards = Internal.copyOf(this.cards);
        r0.auth_data = this.auth_data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
