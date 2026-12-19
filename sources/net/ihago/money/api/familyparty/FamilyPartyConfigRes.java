package net.ihago.money.api.familyparty;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyPartyConfigRes extends AndroidMessage<FamilyPartyConfigRes, Builder> {
    public static final ProtoAdapter<FamilyPartyConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<FamilyPartyConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_VISIBLE = null;
    public static final String DEFAULT_RANDOM_DESC = "";
    public static final String DEFAULT_RANDOM_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_visible;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String random_desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String random_name;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<FamilyPartyConfigRes, Builder> {
        public boolean is_visible;
        public String random_desc;
        public String random_name;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyPartyConfigRes build() {
            return new FamilyPartyConfigRes(this.result, Boolean.valueOf(this.is_visible), this.random_name, this.random_desc, super.buildUnknownFields());
        }

        public Builder is_visible(Boolean r1) {
            this.is_visible = r1.booleanValue();
            return this;
        }

        public Builder random_desc(String r1) {
            this.random_desc = r1;
            return this;
        }

        public Builder random_name(String r1) {
            this.random_name = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyPartyConfigRes> r0 = ProtoAdapter.newMessageAdapter(FamilyPartyConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_VISIBLE = Boolean.FALSE;
    }

    public FamilyPartyConfigRes(Result r7, Boolean r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FamilyPartyConfigRes(Result r2, Boolean r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.is_visible = r3;
        this.random_name = r4;
        this.random_desc = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyPartyConfigRes) == true) goto L8;
        return false;
    L8:
        FamilyPartyConfigRes r6 = (FamilyPartyConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.is_visible, r6.is_visible) == false) goto L19;
        if (Internal.equals(this.random_name, r6.random_name) == false) goto L19;
        if (Internal.equals(this.random_desc, r6.random_desc) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_visible;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.random_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.random_desc;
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
        r0.result = this.result;
        r0.is_visible = this.is_visible.booleanValue();
        r0.random_name = this.random_name;
        r0.random_desc = this.random_desc;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
