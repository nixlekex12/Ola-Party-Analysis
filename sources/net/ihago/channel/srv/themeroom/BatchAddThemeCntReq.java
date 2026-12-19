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
public final class BatchAddThemeCntReq extends AndroidMessage<BatchAddThemeCntReq, Builder> {
    public static final ProtoAdapter<BatchAddThemeCntReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchAddThemeCntReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ThemeAddParam#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ThemeAddParam> params;

    public static final class Builder extends Message.Builder<BatchAddThemeCntReq, Builder> {
        public List<ThemeAddParam> params;

        public Builder() {
            this.params = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchAddThemeCntReq build() {
            return new BatchAddThemeCntReq(this.params, super.buildUnknownFields());
        }

        public Builder params(List<ThemeAddParam> r1) {
            Internal.checkElementsNotNull(r1);
            this.params = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchAddThemeCntReq> r0 = ProtoAdapter.newMessageAdapter(BatchAddThemeCntReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchAddThemeCntReq(List<ThemeAddParam> r2) {
        this(r2, ByteString.EMPTY);
    }

    public BatchAddThemeCntReq(List<ThemeAddParam> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.params = Internal.immutableCopyOf("params", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchAddThemeCntReq) == true) goto L8;
        return false;
    L8:
        BatchAddThemeCntReq r6 = (BatchAddThemeCntReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.params.equals(r6.params) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.params.hashCode();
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
        r0.params = Internal.copyOf(this.params);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
