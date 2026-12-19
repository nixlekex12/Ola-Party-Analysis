package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AuditOpinion extends AndroidMessage<AuditOpinion, Builder> {
    public static final ProtoAdapter<AuditOpinion> ADAPTER = null;
    public static final Parcelable.Creator<AuditOpinion> CREATOR = null;
    public static final String DEFAULT_DETAIL_REASON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> attachment_urls;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String detail_reason;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.Script#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Script> scripts;

    public static final class Builder extends Message.Builder<AuditOpinion, Builder> {
        public List<String> attachment_urls;
        public String detail_reason;
        public List<Script> scripts;

        public Builder() {
            this.scripts = Internal.newMutableList();
            this.attachment_urls = Internal.newMutableList();
        }

        public Builder attachment_urls(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.attachment_urls = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AuditOpinion build() {
            return new AuditOpinion(this.detail_reason, this.scripts, this.attachment_urls, super.buildUnknownFields());
        }

        public Builder detail_reason(String r1) {
            this.detail_reason = r1;
            return this;
        }

        public Builder scripts(List<Script> r1) {
            Internal.checkElementsNotNull(r1);
            this.scripts = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AuditOpinion> r0 = ProtoAdapter.newMessageAdapter(AuditOpinion.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AuditOpinion(String r2, List<Script> r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AuditOpinion(String r2, List<Script> r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.detail_reason = r2;
        this.scripts = Internal.immutableCopyOf("scripts", r3);
        this.attachment_urls = Internal.immutableCopyOf("attachment_urls", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AuditOpinion) == true) goto L8;
        return false;
    L8:
        AuditOpinion r6 = (AuditOpinion) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.detail_reason, r6.detail_reason) == false) goto L17;
        if (this.scripts.equals(r6.scripts) == false) goto L17;
        if (this.attachment_urls.equals(r6.attachment_urls) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.detail_reason;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.scripts.hashCode()) * 37) + this.attachment_urls.hashCode();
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
        r0.detail_reason = this.detail_reason;
        r0.scripts = Internal.copyOf(this.scripts);
        r0.attachment_urls = Internal.copyOf(this.attachment_urls);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
