package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPersonalTaskRes extends AndroidMessage<GetPersonalTaskRes, Builder> {
    public static final ProtoAdapter<GetPersonalTaskRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPersonalTaskRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.family.Member#ADAPTER", tag = 10)
    public final Member member;

    @WireField(adapter = "net.ihago.money.api.family.MemberLabel#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<MemberLabel> member_labels;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.family.PersonalTask#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<PersonalTask> tasks;

    public static final class Builder extends Message.Builder<GetPersonalTaskRes, Builder> {
        public Member member;
        public List<MemberLabel> member_labels;
        public Result result;
        public List<PersonalTask> tasks;

        public Builder() {
            this.member_labels = Internal.newMutableList();
            this.tasks = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPersonalTaskRes build() {
            return new GetPersonalTaskRes(this.result, this.member, this.member_labels, this.tasks, super.buildUnknownFields());
        }

        public Builder member(Member r1) {
            this.member = r1;
            return this;
        }

        public Builder member_labels(List<MemberLabel> r1) {
            Internal.checkElementsNotNull(r1);
            this.member_labels = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tasks(List<PersonalTask> r1) {
            Internal.checkElementsNotNull(r1);
            this.tasks = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPersonalTaskRes> r0 = ProtoAdapter.newMessageAdapter(GetPersonalTaskRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPersonalTaskRes(Result r7, Member r8, List<MemberLabel> r9, List<PersonalTask> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetPersonalTaskRes(Result r2, Member r3, List<MemberLabel> r4, List<PersonalTask> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.member = r3;
        this.member_labels = Internal.immutableCopyOf("member_labels", r4);
        this.tasks = Internal.immutableCopyOf("tasks", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPersonalTaskRes) == true) goto L8;
        return false;
    L8:
        GetPersonalTaskRes r6 = (GetPersonalTaskRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.member, r6.member) == false) goto L19;
        if (this.member_labels.equals(r6.member_labels) == false) goto L19;
        if (this.tasks.equals(r6.tasks) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Member r6 = this.member;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.member_labels.hashCode()) * 37) + this.tasks.hashCode();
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
        r0.result = this.result;
        r0.member = this.member;
        r0.member_labels = Internal.copyOf(this.member_labels);
        r0.tasks = Internal.copyOf(this.tasks);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
