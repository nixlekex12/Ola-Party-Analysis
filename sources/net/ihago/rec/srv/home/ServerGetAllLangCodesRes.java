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
public final class ServerGetAllLangCodesRes extends AndroidMessage<ServerGetAllLangCodesRes, Builder> {
    public static final ProtoAdapter<ServerGetAllLangCodesRes> ADAPTER = null;
    public static final Parcelable.Creator<ServerGetAllLangCodesRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public final List<String> langs;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<ServerGetAllLangCodesRes, Builder> {
        public List<String> langs;
        public Result result;

        public Builder() {
            this.langs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerGetAllLangCodesRes build() {
            return new ServerGetAllLangCodesRes(this.result, this.langs, super.buildUnknownFields());
        }

        public Builder langs(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.langs = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ServerGetAllLangCodesRes> r0 = ProtoAdapter.newMessageAdapter(ServerGetAllLangCodesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ServerGetAllLangCodesRes(Result r2, List<String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ServerGetAllLangCodesRes(Result r2, List<String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.langs = Internal.immutableCopyOf("langs", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerGetAllLangCodesRes) == true) goto L8;
        return false;
    L8:
        ServerGetAllLangCodesRes r6 = (ServerGetAllLangCodesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.langs.equals(r6.langs) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.langs.hashCode();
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
        r0.langs = Internal.copyOf(this.langs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
