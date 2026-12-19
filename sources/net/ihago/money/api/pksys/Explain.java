package net.ihago.money.api.pksys;

import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Explain extends AndroidMessage<Explain, Builder> {
    public static final ProtoAdapter<Explain> ADAPTER = null;
    public static final Parcelable.Creator<Explain> CREATOR = null;
    public static final String DEFAULT_TEXT = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> url;

    public static final class Builder extends Message.Builder<Explain, Builder> {
        public String text;
        public String title;
        public List<String> url;

        public Builder() {
            this.url = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Explain build() {
            return new Explain(this.title, this.text, this.url, super.buildUnknownFields());
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder url(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Explain> r0 = ProtoAdapter.newMessageAdapter(Explain.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public Explain(String r2, String r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public Explain(String r2, String r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.title = r2;
        this.text = r3;
        this.url = Internal.immutableCopyOf(RemoteMessageConst.Notification.URL, r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Explain) == true) goto L8;
        return false;
    L8:
        Explain r6 = (Explain) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.title, r6.title) == false) goto L17;
        if (Internal.equals(this.text, r6.text) == false) goto L17;
        if (this.url.equals(r6.url) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.title;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.text;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.url.hashCode();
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
        r0.title = this.title;
        r0.text = this.text;
        r0.url = Internal.copyOf(this.url);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
