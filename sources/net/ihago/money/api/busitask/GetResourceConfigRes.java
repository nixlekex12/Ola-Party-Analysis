package net.ihago.money.api.busitask;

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
public final class GetResourceConfigRes extends AndroidMessage<GetResourceConfigRes, Builder> {
    public static final ProtoAdapter<GetResourceConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetResourceConfigRes> CREATOR = null;
    public static final String DEFAULT_CUR_VER = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String cur_ver;

    @WireField(adapter = "net.ihago.money.api.busitask.LvResourceMeta#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<LvResourceMeta> res;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetResourceConfigRes, Builder> {
        public String cur_ver;
        public List<LvResourceMeta> res;
        public Result result;

        public Builder() {
            this.res = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetResourceConfigRes build() {
            return new GetResourceConfigRes(this.result, this.cur_ver, this.res, super.buildUnknownFields());
        }

        public Builder cur_ver(String r1) {
            this.cur_ver = r1;
            return this;
        }

        public Builder res(List<LvResourceMeta> r1) {
            Internal.checkElementsNotNull(r1);
            this.res = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetResourceConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetResourceConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetResourceConfigRes(Result r2, String r3, List<LvResourceMeta> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetResourceConfigRes(Result r2, String r3, List<LvResourceMeta> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.cur_ver = r3;
        this.res = Internal.immutableCopyOf("res", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetResourceConfigRes) == true) goto L8;
        return false;
    L8:
        GetResourceConfigRes r6 = (GetResourceConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.cur_ver, r6.cur_ver) == false) goto L17;
        if (this.res.equals(r6.res) == false) goto L17;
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
        String r6 = this.cur_ver;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.res.hashCode();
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
        r0.cur_ver = this.cur_ver;
        r0.res = Internal.copyOf(this.res);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
