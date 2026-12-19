package net.ihago.money.api.roomnotify;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FloatingMsTypeNormal extends AndroidMessage<FloatingMsTypeNormal, Builder> {
    public static final ProtoAdapter<FloatingMsTypeNormal> ADAPTER = null;
    public static final Parcelable.Creator<FloatingMsTypeNormal> CREATOR = null;
    public static final String DEFAULT_BODY = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String body;

    @WireField(adapter = "net.ihago.money.api.roomnotify.Button#ADAPTER", tag = 10)
    public final Button button;

    @WireField(adapter = "net.ihago.money.api.roomnotify.Resource#ADAPTER", tag = 1)
    public final Resource left_res;

    @WireField(adapter = "net.ihago.money.api.roomnotify.RichTxt#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<RichTxt> rich_txts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String title;

    public static final class Builder extends Message.Builder<FloatingMsTypeNormal, Builder> {
        public String body;
        public Button button;
        public Resource left_res;
        public List<RichTxt> rich_txts;
        public String title;

        public Builder() {
            this.rich_txts = Internal.newMutableList();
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
        public FloatingMsTypeNormal build() {
            return new FloatingMsTypeNormal(this.left_res, this.title, this.body, this.rich_txts, this.button, super.buildUnknownFields());
        }

        public Builder button(Button r1) {
            this.button = r1;
            return this;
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

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FloatingMsTypeNormal> r0 = ProtoAdapter.newMessageAdapter(FloatingMsTypeNormal.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public FloatingMsTypeNormal(Resource r8, String r9, String r10, List<RichTxt> r11, Button r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public FloatingMsTypeNormal(Resource r2, String r3, String r4, List<RichTxt> r5, Button r6, ByteString r7) {
        super(ADAPTER, r7);
        this.left_res = r2;
        this.title = r3;
        this.body = r4;
        this.rich_txts = Internal.immutableCopyOf("rich_txts", r5);
        this.button = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FloatingMsTypeNormal) == true) goto L8;
        return false;
    L8:
        FloatingMsTypeNormal r6 = (FloatingMsTypeNormal) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.left_res, r6.left_res) == false) goto L21;
        if (Internal.equals(this.title, r6.title) == false) goto L21;
        if (Internal.equals(this.body, r6.body) == false) goto L21;
        if (this.rich_txts.equals(r6.rich_txts) == false) goto L21;
        if (Internal.equals(this.button, r6.button) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Resource r2 = this.left_res;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.body;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.rich_txts.hashCode()) * 37;
        Button r12 = this.button;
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
        r0.left_res = this.left_res;
        r0.title = this.title;
        r0.body = this.body;
        r0.rich_txts = Internal.copyOf(this.rich_txts);
        r0.button = this.button;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
