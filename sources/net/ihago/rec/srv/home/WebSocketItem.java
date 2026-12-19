package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WebSocketItem extends AndroidMessage<WebSocketItem, Builder> {
    public static final ProtoAdapter<WebSocketItem> ADAPTER = null;
    public static final Parcelable.Creator<WebSocketItem> CREATOR = null;
    public static final String DEFAULT_DOMAIN = "";
    public static final String DEFAULT_GROUTER = "";
    public static final Integer DEFAULT_PORT = null;
    public static final Integer DEFAULT_REGION = null;
    public static final String DEFAULT_SCHEME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String domain;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String grouter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> ispList;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer port;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer region;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String scheme;

    public static final class Builder extends Message.Builder<WebSocketItem, Builder> {
        public String domain;
        public String grouter;
        public List<String> ispList;
        public int port;
        public int region;
        public String scheme;

        public Builder() {
            this.ispList = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WebSocketItem build() {
            return new WebSocketItem(this.scheme, this.domain, Integer.valueOf(this.port), this.ispList, Integer.valueOf(this.region), this.grouter, super.buildUnknownFields());
        }

        public Builder domain(String r1) {
            this.domain = r1;
            return this;
        }

        public Builder grouter(String r1) {
            this.grouter = r1;
            return this;
        }

        public Builder ispList(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.ispList = r1;
            return this;
        }

        public Builder port(Integer r1) {
            this.port = r1.intValue();
            return this;
        }

        public Builder region(Integer r1) {
            this.region = r1.intValue();
            return this;
        }

        public Builder scheme(String r1) {
            this.scheme = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<WebSocketItem> r0 = ProtoAdapter.newMessageAdapter(WebSocketItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PORT = 0;
        DEFAULT_REGION = 0;
    }

    public WebSocketItem(String r9, String r10, Integer r11, List<String> r12, Integer r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public WebSocketItem(String r2, String r3, Integer r4, List<String> r5, Integer r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.scheme = r2;
        this.domain = r3;
        this.port = r4;
        this.ispList = Internal.immutableCopyOf("ispList", r5);
        this.region = r6;
        this.grouter = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WebSocketItem) == true) goto L8;
        return false;
    L8:
        WebSocketItem r6 = (WebSocketItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.scheme, r6.scheme) == false) goto L23;
        if (Internal.equals(this.domain, r6.domain) == false) goto L23;
        if (Internal.equals(this.port, r6.port) == false) goto L23;
        if (this.ispList.equals(r6.ispList) == false) goto L23;
        if (Internal.equals(this.region, r6.region) == false) goto L23;
        if (Internal.equals(this.grouter, r6.grouter) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.scheme;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.domain;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.port;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.ispList.hashCode()) * 37;
        Integer r12 = this.region;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.grouter;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.scheme = this.scheme;
        r0.domain = this.domain;
        r0.port = this.port.intValue();
        r0.ispList = Internal.copyOf(this.ispList);
        r0.region = this.region.intValue();
        r0.grouter = this.grouter;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
