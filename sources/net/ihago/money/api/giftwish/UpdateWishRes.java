package net.ihago.money.api.giftwish;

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
public final class UpdateWishRes extends AndroidMessage<UpdateWishRes, Builder> {
    public static final ProtoAdapter<UpdateWishRes> ADAPTER = null;
    public static final Parcelable.Creator<UpdateWishRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.giftwish.GiftWishItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<GiftWishItem> giftwish_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> risk_text;

    public static final class Builder extends Message.Builder<UpdateWishRes, Builder> {
        public List<GiftWishItem> giftwish_list;
        public Result result;
        public List<String> risk_text;

        public Builder() {
            this.giftwish_list = Internal.newMutableList();
            this.risk_text = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateWishRes build() {
            return new UpdateWishRes(this.result, this.giftwish_list, this.risk_text, super.buildUnknownFields());
        }

        public Builder giftwish_list(List<GiftWishItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.giftwish_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder risk_text(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.risk_text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateWishRes> r0 = ProtoAdapter.newMessageAdapter(UpdateWishRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UpdateWishRes(Result r2, List<GiftWishItem> r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UpdateWishRes(Result r2, List<GiftWishItem> r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.giftwish_list = Internal.immutableCopyOf("giftwish_list", r3);
        this.risk_text = Internal.immutableCopyOf("risk_text", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateWishRes) == true) goto L8;
        return false;
    L8:
        UpdateWishRes r6 = (UpdateWishRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.giftwish_list.equals(r6.giftwish_list) == false) goto L17;
        if (this.risk_text.equals(r6.risk_text) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.giftwish_list.hashCode()) * 37) + this.risk_text.hashCode();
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
        r0.result = this.result;
        r0.giftwish_list = Internal.copyOf(this.giftwish_list);
        r0.risk_text = Internal.copyOf(this.risk_text);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
