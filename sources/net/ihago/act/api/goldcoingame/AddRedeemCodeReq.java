package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AddRedeemCodeReq extends AndroidMessage<AddRedeemCodeReq, Builder> {
    public static final ProtoAdapter<AddRedeemCodeReq> ADAPTER = null;
    public static final Parcelable.Creator<AddRedeemCodeReq> CREATOR = null;
    public static final String DEFAULT_REDEEMCODE_REMAIN_KEY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Map<Integer, String> item_id_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> redeem_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String redeemcode_remain_key;

    public static final class Builder extends Message.Builder<AddRedeemCodeReq, Builder> {
        public BaseReq base;
        public Map<Integer, String> item_id_info;
        public List<String> redeem_code;
        public String redeemcode_remain_key;

        public Builder() {
            this.redeem_code = Internal.newMutableList();
            this.item_id_info = Internal.newMutableMap();
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddRedeemCodeReq build() {
            return new AddRedeemCodeReq(this.base, this.redeemcode_remain_key, this.redeem_code, this.item_id_info, super.buildUnknownFields());
        }

        public Builder item_id_info(Map<Integer, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.item_id_info = r1;
            return this;
        }

        public Builder redeem_code(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.redeem_code = r1;
            return this;
        }

        public Builder redeemcode_remain_key(String r1) {
            this.redeemcode_remain_key = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AddRedeemCodeReq> r0 = ProtoAdapter.newMessageAdapter(AddRedeemCodeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AddRedeemCodeReq(BaseReq r7, String r8, List<String> r9, Map<Integer, String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AddRedeemCodeReq(BaseReq r2, String r3, List<String> r4, Map<Integer, String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.base = r2;
        this.redeemcode_remain_key = r3;
        this.redeem_code = Internal.immutableCopyOf("redeem_code", r4);
        this.item_id_info = Internal.immutableCopyOf("item_id_info", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddRedeemCodeReq) == true) goto L8;
        return false;
    L8:
        AddRedeemCodeReq r6 = (AddRedeemCodeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L19;
        if (Internal.equals(this.redeemcode_remain_key, r6.redeemcode_remain_key) == false) goto L19;
        if (this.redeem_code.equals(r6.redeem_code) == false) goto L19;
        if (this.item_id_info.equals(r6.item_id_info) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.redeemcode_remain_key;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.redeem_code.hashCode()) * 37) + this.item_id_info.hashCode();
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
        r0.base = this.base;
        r0.redeemcode_remain_key = this.redeemcode_remain_key;
        r0.redeem_code = Internal.copyOf(this.redeem_code);
        r0.item_id_info = Internal.copyOf(this.item_id_info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
