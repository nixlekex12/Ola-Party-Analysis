package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyUpgrade extends AndroidMessage<FamilyUpgrade, Builder> {
    public static final ProtoAdapter<FamilyUpgrade> ADAPTER = null;
    public static final Parcelable.Creator<FamilyUpgrade> CREATOR = null;
    public static final String DEFAULT_FID = "";
    public static final Integer DEFAULT_LV = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer lv;

    public static final class Builder extends Message.Builder<FamilyUpgrade, Builder> {
        public String fid;
        public int lv;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyUpgrade build() {
            return new FamilyUpgrade(this.fid, Integer.valueOf(this.lv), super.buildUnknownFields());
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyUpgrade> r0 = ProtoAdapter.newMessageAdapter(FamilyUpgrade.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0;
    }

    public FamilyUpgrade(String r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public FamilyUpgrade(String r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.fid = r2;
        this.lv = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyUpgrade) == true) goto L8;
        return false;
    L8:
        FamilyUpgrade r6 = (FamilyUpgrade) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.fid, r6.fid) == false) goto L15;
        if (Internal.equals(this.lv, r6.lv) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.fid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.lv;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.fid = this.fid;
        r0.lv = this.lv.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
