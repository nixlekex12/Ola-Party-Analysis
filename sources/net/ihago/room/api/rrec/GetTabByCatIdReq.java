package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTabByCatIdReq extends AndroidMessage<GetTabByCatIdReq, Builder> {
    public static final ProtoAdapter<GetTabByCatIdReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTabByCatIdReq> CREATOR = null;
    public static final String DEFAULT_ALGO_SPEC = "";
    public static final ECategory DEFAULT_CAT = null;
    public static final String DEFAULT_DEEPLINK = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _cat_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String algo_spec;

    @WireField(adapter = "net.ihago.room.api.rrec.ECategory#ADAPTER", tag = 2)
    public final ECategory cat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String deeplink;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    public static final class Builder extends Message.Builder<GetTabByCatIdReq, Builder> {
        private int _cat_value;
        public String algo_spec;
        public ECategory cat;
        public String deeplink;
        public Page page;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._cat_value = r1;
            return r1;
        }

        public Builder algo_spec(String r1) {
            this.algo_spec = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabByCatIdReq build() {
            return new GetTabByCatIdReq(this.page, this.cat, this._cat_value, this.algo_spec, this.deeplink, super.buildUnknownFields());
        }

        public Builder cat(ECategory r2) {
            this.cat = r2;
            if (r2 == ECategory.UNRECOGNIZED) goto L5;
            this._cat_value = r2.getValue();
        L5:
            return this;
        }

        public Builder deeplink(String r1) {
            this.deeplink = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTabByCatIdReq> r0 = ProtoAdapter.newMessageAdapter(GetTabByCatIdReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CAT = ECategory.ERecommend;
    }

    public GetTabByCatIdReq(Page r8, ECategory r9, int r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetTabByCatIdReq(Page r2, ECategory r3, int r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_CAT.getValue();
        this.page = r2;
        this.cat = r3;
        this._cat_value = r4;
        this.algo_spec = r5;
        this.deeplink = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabByCatIdReq) == true) goto L8;
        return false;
    L8:
        GetTabByCatIdReq r6 = (GetTabByCatIdReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (Internal.equals(this.cat, r6.cat) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._cat_value), Integer.valueOf(r6._cat_value)) == false) goto L21;
        if (Internal.equals(this.algo_spec, r6.algo_spec) == false) goto L21;
        if (Internal.equals(this.deeplink, r6.deeplink) == false) goto L21;
        return true;
    }

    public final int getCatValue() {
        return this._cat_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ECategory r6 = this.cat;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._cat_value) * 37;
        String r9 = this.algo_spec;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.deeplink;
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
        r0.page = this.page;
        r0.cat = this.cat;
        Builder.access$002(r0, this._cat_value);
        r0.algo_spec = this.algo_spec;
        r0.deeplink = this.deeplink;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
