package net.ihago.rec.srv.home;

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
public final class GetIMGameListRes extends AndroidMessage<GetIMGameListRes, Builder> {
    public static final ProtoAdapter<GetIMGameListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetIMGameListRes> CREATOR = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> Sides;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String Token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public final List<String> Tops;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetIMGameListRes, Builder> {
        public List<String> Sides;
        public String Token;
        public List<String> Tops;
        public Result result;

        public Builder() {
            this.Tops = Internal.newMutableList();
            this.Sides = Internal.newMutableList();
        }

        public Builder Sides(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.Sides = r1;
            return this;
        }

        public Builder Token(String r1) {
            this.Token = r1;
            return this;
        }

        public Builder Tops(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.Tops = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetIMGameListRes build() {
            return new GetIMGameListRes(this.result, this.Tops, this.Sides, this.Token, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetIMGameListRes> r0 = ProtoAdapter.newMessageAdapter(GetIMGameListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetIMGameListRes(Result r7, List<String> r8, List<String> r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetIMGameListRes(Result r2, List<String> r3, List<String> r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.Tops = Internal.immutableCopyOf("Tops", r3);
        this.Sides = Internal.immutableCopyOf("Sides", r4);
        this.Token = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetIMGameListRes) == true) goto L8;
        return false;
    L8:
        GetIMGameListRes r6 = (GetIMGameListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.Tops.equals(r6.Tops) == false) goto L19;
        if (this.Sides.equals(r6.Sides) == false) goto L19;
        if (Internal.equals(this.Token, r6.Token) == false) goto L19;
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
        int r5 = (((((r1 + r4) * 37) + this.Tops.hashCode()) * 37) + this.Sides.hashCode()) * 37;
        String r6 = this.Token;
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
        r0.Tops = Internal.copyOf(this.Tops);
        r0.Sides = Internal.copyOf(this.Sides);
        r0.Token = this.Token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
