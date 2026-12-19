package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetMemberLabelReq extends AndroidMessage<SetMemberLabelReq, Builder> {
    public static final ProtoAdapter<SetMemberLabelReq> ADAPTER = null;
    public static final Parcelable.Creator<SetMemberLabelReq> CREATOR = null;
    public static final String DEFAULT_FID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String fid;

    @WireField(adapter = "net.ihago.money.api.family.MemberLabel#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<MemberLabel> member_labels;

    public static final class Builder extends Message.Builder<SetMemberLabelReq, Builder> {
        public String fid;
        public List<MemberLabel> member_labels;

        public Builder() {
            this.member_labels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetMemberLabelReq build() {
            return new SetMemberLabelReq(this.fid, this.member_labels, super.buildUnknownFields());
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder member_labels(List<MemberLabel> r1) {
            Internal.checkElementsNotNull(r1);
            this.member_labels = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetMemberLabelReq> r0 = ProtoAdapter.newMessageAdapter(SetMemberLabelReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SetMemberLabelReq(String r2, List<MemberLabel> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SetMemberLabelReq(String r2, List<MemberLabel> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.fid = r2;
        this.member_labels = Internal.immutableCopyOf("member_labels", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetMemberLabelReq) == true) goto L8;
        return false;
    L8:
        SetMemberLabelReq r6 = (SetMemberLabelReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.fid, r6.fid) == false) goto L15;
        if (this.member_labels.equals(r6.member_labels) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.fid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.member_labels.hashCode();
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
        r0.fid = this.fid;
        r0.member_labels = Internal.copyOf(this.member_labels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
