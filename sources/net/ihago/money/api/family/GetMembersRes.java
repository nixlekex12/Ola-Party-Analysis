package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMembersRes extends AndroidMessage<GetMembersRes, Builder> {
    public static final ProtoAdapter<GetMembersRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMembersRes> CREATOR = null;
    public static final Integer DEFAULT_MEMBER_ROLE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.family.MemberLabel#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<MemberLabel> member_labels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer member_role;

    @WireField(adapter = "net.ihago.money.api.family.Member#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Member> members;

    @WireField(adapter = "common.Page#ADAPTER", tag = 9)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMembersRes, Builder> {
        public List<MemberLabel> member_labels;
        public int member_role;
        public List<Member> members;
        public Page page;
        public Result result;

        public Builder() {
            this.members = Internal.newMutableList();
            this.member_labels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMembersRes build() {
            return new GetMembersRes(this.result, this.page, this.members, this.member_labels, Integer.valueOf(this.member_role), super.buildUnknownFields());
        }

        public Builder member_labels(List<MemberLabel> r1) {
            Internal.checkElementsNotNull(r1);
            this.member_labels = r1;
            return this;
        }

        public Builder member_role(Integer r1) {
            this.member_role = r1.intValue();
            return this;
        }

        public Builder members(List<Member> r1) {
            Internal.checkElementsNotNull(r1);
            this.members = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMembersRes> r0 = ProtoAdapter.newMessageAdapter(GetMembersRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MEMBER_ROLE = 0;
    }

    public GetMembersRes(Result r8, Page r9, List<Member> r10, List<MemberLabel> r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetMembersRes(Result r2, Page r3, List<Member> r4, List<MemberLabel> r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.page = r3;
        this.members = Internal.immutableCopyOf("members", r4);
        this.member_labels = Internal.immutableCopyOf("member_labels", r5);
        this.member_role = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMembersRes) == true) goto L8;
        return false;
    L8:
        GetMembersRes r6 = (GetMembersRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (this.members.equals(r6.members) == false) goto L21;
        if (this.member_labels.equals(r6.member_labels) == false) goto L21;
        if (Internal.equals(this.member_role, r6.member_role) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.members.hashCode()) * 37) + this.member_labels.hashCode()) * 37;
        Integer r9 = this.member_role;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.page = this.page;
        r0.members = Internal.copyOf(this.members);
        r0.member_labels = Internal.copyOf(this.member_labels);
        r0.member_role = this.member_role.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
