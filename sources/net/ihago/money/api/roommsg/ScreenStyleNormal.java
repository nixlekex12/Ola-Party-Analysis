package net.ihago.money.api.roommsg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ScreenStyleNormal extends AndroidMessage<ScreenStyleNormal, Builder> {
    public static final ProtoAdapter<ScreenStyleNormal> ADAPTER = null;
    public static final Parcelable.Creator<ScreenStyleNormal> CREATOR = null;
    public static final String DEFAULT_BODY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.roommsg.Resource#ADAPTER", tag = 1)
    public final Resource bg_res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String body;

    @WireField(adapter = "net.ihago.money.api.roommsg.Resource#ADAPTER", tag = 2)
    public final Resource left_res;

    @WireField(adapter = "net.ihago.money.api.roommsg.RichTxt#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<RichTxt> rich_txts;

    public static final class Builder extends Message.Builder<ScreenStyleNormal, Builder> {
        public Resource bg_res;
        public String body;
        public Resource left_res;
        public List<RichTxt> rich_txts;

        public Builder() {
            this.rich_txts = Internal.newMutableList();
        }

        public Builder bg_res(Resource r1) {
            this.bg_res = r1;
            return this;
        }

        public Builder body(String r1) {
            this.body = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ScreenStyleNormal build() {
            return new ScreenStyleNormal(this.bg_res, this.left_res, this.body, this.rich_txts, super.buildUnknownFields());
        }

        public Builder left_res(Resource r1) {
            this.left_res = r1;
            return this;
        }

        public Builder rich_txts(List<RichTxt> r1) {
            Internal.checkElementsNotNull(r1);
            this.rich_txts = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ScreenStyleNormal> r0 = ProtoAdapter.newMessageAdapter(ScreenStyleNormal.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ScreenStyleNormal(Resource r7, Resource r8, String r9, List<RichTxt> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ScreenStyleNormal(Resource r2, Resource r3, String r4, List<RichTxt> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.bg_res = r2;
        this.left_res = r3;
        this.body = r4;
        this.rich_txts = Internal.immutableCopyOf("rich_txts", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ScreenStyleNormal) == true) goto L8;
        return false;
    L8:
        ScreenStyleNormal r6 = (ScreenStyleNormal) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.bg_res, r6.bg_res) == false) goto L19;
        if (Internal.equals(this.left_res, r6.left_res) == false) goto L19;
        if (Internal.equals(this.body, r6.body) == false) goto L19;
        if (this.rich_txts.equals(r6.rich_txts) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Resource r2 = this.bg_res;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Resource r6 = this.left_res;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.body;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.rich_txts.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.bg_res = this.bg_res;
        r0.left_res = this.left_res;
        r0.body = this.body;
        r0.rich_txts = Internal.copyOf(this.rich_txts);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
