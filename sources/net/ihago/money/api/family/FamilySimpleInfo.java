package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import moneycom.yy.hiyo.proto.User;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilySimpleInfo extends AndroidMessage<FamilySimpleInfo, Builder> {
    public static final ProtoAdapter<FamilySimpleInfo> ADAPTER = null;
    public static final Parcelable.Creator<FamilySimpleInfo> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.family.FamilyLvInfo#ADAPTER", tag = 1)
    public final FamilyLvInfo family_info;

    @WireField(adapter = "moneycom.yy.hiyo.proto.User#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<User> top_members;

    public static final class Builder extends Message.Builder<FamilySimpleInfo, Builder> {
        public FamilyLvInfo family_info;
        public List<User> top_members;

        public Builder() {
            this.top_members = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilySimpleInfo build() {
            return new FamilySimpleInfo(this.family_info, this.top_members, super.buildUnknownFields());
        }

        public Builder family_info(FamilyLvInfo r1) {
            this.family_info = r1;
            return this;
        }

        public Builder top_members(List<User> r1) {
            Internal.checkElementsNotNull(r1);
            this.top_members = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FamilySimpleInfo> r0 = ProtoAdapter.newMessageAdapter(FamilySimpleInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public FamilySimpleInfo(FamilyLvInfo r2, List<User> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public FamilySimpleInfo(FamilyLvInfo r2, List<User> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.family_info = r2;
        this.top_members = Internal.immutableCopyOf("top_members", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilySimpleInfo) == true) goto L8;
        return false;
    L8:
        FamilySimpleInfo r6 = (FamilySimpleInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.family_info, r6.family_info) == false) goto L15;
        if (this.top_members.equals(r6.top_members) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        FamilyLvInfo r2 = this.family_info;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.top_members.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.family_info = this.family_info;
        r0.top_members = Internal.copyOf(this.top_members);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
