package net.ihago.money.api.newcomerguide;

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
public final class WhiteUserLabelRes extends AndroidMessage<WhiteUserLabelRes, Builder> {
    public static final ProtoAdapter<WhiteUserLabelRes> ADAPTER = null;
    public static final Parcelable.Creator<WhiteUserLabelRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_WHITE_USER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_white_user;

    @WireField(adapter = "net.ihago.money.api.newcomerguide.LabelInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<LabelInfo> label_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<WhiteUserLabelRes, Builder> {
        public boolean is_white_user;
        public List<LabelInfo> label_list;
        public Result result;

        public Builder() {
            this.label_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WhiteUserLabelRes build() {
            return new WhiteUserLabelRes(this.result, Boolean.valueOf(this.is_white_user), this.label_list, super.buildUnknownFields());
        }

        public Builder is_white_user(Boolean r1) {
            this.is_white_user = r1.booleanValue();
            return this;
        }

        public Builder label_list(List<LabelInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.label_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<WhiteUserLabelRes> r0 = ProtoAdapter.newMessageAdapter(WhiteUserLabelRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_WHITE_USER = Boolean.FALSE;
    }

    public WhiteUserLabelRes(Result r2, Boolean r3, List<LabelInfo> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public WhiteUserLabelRes(Result r2, Boolean r3, List<LabelInfo> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.is_white_user = r3;
        this.label_list = Internal.immutableCopyOf("label_list", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WhiteUserLabelRes) == true) goto L8;
        return false;
    L8:
        WhiteUserLabelRes r6 = (WhiteUserLabelRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.is_white_user, r6.is_white_user) == false) goto L17;
        if (this.label_list.equals(r6.label_list) == false) goto L17;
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
        Boolean r6 = this.is_white_user;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.label_list.hashCode();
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
        r0.is_white_user = this.is_white_user.booleanValue();
        r0.label_list = Internal.copyOf(this.label_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
