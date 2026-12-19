package net.ihago.money.api.newuserlabel;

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
public final class InquireLabelRes extends AndroidMessage<InquireLabelRes, Builder> {
    public static final ProtoAdapter<InquireLabelRes> ADAPTER = null;
    public static final Parcelable.Creator<InquireLabelRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.newuserlabel.Label#ADAPTER", tag = 11)
    public final Label label;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 10)
    public final List<Integer> user_types;

    public static final class Builder extends Message.Builder<InquireLabelRes, Builder> {
        public Label label;
        public Result result;
        public List<Integer> user_types;

        public Builder() {
            this.user_types = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InquireLabelRes build() {
            return new InquireLabelRes(this.result, this.user_types, this.label, super.buildUnknownFields());
        }

        public Builder label(Label r1) {
            this.label = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder user_types(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_types = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<InquireLabelRes> r0 = ProtoAdapter.newMessageAdapter(InquireLabelRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public InquireLabelRes(Result r2, List<Integer> r3, Label r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public InquireLabelRes(Result r2, List<Integer> r3, Label r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.user_types = Internal.immutableCopyOf("user_types", r3);
        this.label = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InquireLabelRes) == true) goto L8;
        return false;
    L8:
        InquireLabelRes r6 = (InquireLabelRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.user_types.equals(r6.user_types) == false) goto L17;
        if (Internal.equals(this.label, r6.label) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.user_types.hashCode()) * 37;
        Label r6 = this.label;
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
        r0.result = this.result;
        r0.user_types = Internal.copyOf(this.user_types);
        r0.label = this.label;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
