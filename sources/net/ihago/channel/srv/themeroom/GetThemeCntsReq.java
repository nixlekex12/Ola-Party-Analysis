package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetThemeCntsReq extends AndroidMessage<GetThemeCntsReq, Builder> {
    public static final ProtoAdapter<GetThemeCntsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetThemeCntsReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 1)
    public final List<Integer> theme_ids;

    public static final class Builder extends Message.Builder<GetThemeCntsReq, Builder> {
        public List<Integer> theme_ids;

        public Builder() {
            this.theme_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetThemeCntsReq build() {
            return new GetThemeCntsReq(this.theme_ids, super.buildUnknownFields());
        }

        public Builder theme_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.theme_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetThemeCntsReq> r0 = ProtoAdapter.newMessageAdapter(GetThemeCntsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetThemeCntsReq(List<Integer> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetThemeCntsReq(List<Integer> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.theme_ids = Internal.immutableCopyOf("theme_ids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetThemeCntsReq) == true) goto L8;
        return false;
    L8:
        GetThemeCntsReq r6 = (GetThemeCntsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.theme_ids.equals(r6.theme_ids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.theme_ids.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.theme_ids = Internal.copyOf(this.theme_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
