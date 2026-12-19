package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfAudit {

    public static final class AuditReportReq extends h {
        private static volatile AuditReportReq[] _emptyArray;
        public String appId;
        public boolean audioDecode;
        public int auditChannel;
        public int auditType;
        public String content;
        public String ext;
        public String ip;
        public int reportType;
        public long reportUid;
        public String serial;
        public long sid;
        public long ssid;
        public long uid;

        public AuditReportReq() {
            clear();
        }

        public static AuditReportReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new AuditReportReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static AuditReportReq parseFrom(a r1) throws IOException {
            return new AuditReportReq().mergeFrom(r1);
        }

        public static AuditReportReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (AuditReportReq) h.mergeFrom(new AuditReportReq(), r1);
        }

        public AuditReportReq clear() {
            this.appId = "";
            this.auditChannel = 0;
            this.auditType = 0;
            this.serial = "";
            this.content = "";
            this.uid = 0;
            this.sid = 0;
            this.ssid = 0;
            this.ip = "";
            this.reportUid = 0;
            this.reportType = 0;
            this.ext = "";
            this.audioDecode = false;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.appId.equals("") == true) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.appId);
        L5:
            int r1 = this.auditChannel;
            if (r1 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r1);
        L8:
            int r2 = this.auditType;
            if (r2 == 0) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r2);
        L12:
            if (this.serial.equals("") == true) goto L15;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(4, this.serial);
        L15:
            if (this.content.equals("") == true) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(5, this.content);
        L17:
            long r3 = this.uid;
            if (r3 == 0) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(6, r3);
        L20:
            long r4 = this.sid;
            if (r4 == 0) goto L23;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(7, r4);
        L23:
            long r5 = this.ssid;
            if (r5 == 0) goto L27;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(8, r5);
        L27:
            if (this.ip.equals("") == true) goto L29;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(9, this.ip);
        L29:
            long r6 = this.reportUid;
            if (r6 == 0) goto L32;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(10, r6);
        L32:
            int r7 = this.reportType;
            if (r7 == 0) goto L36;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(11, r7);
        L36:
            if (this.ext.equals("") == true) goto L38;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(12, this.ext);
        L38:
            boolean r8 = this.audioDecode;
            if (r8 == true) goto L41;
            return r0;
        L41:
            return r0 + CodedOutputByteBufferNano.computeBoolSize(13, r8);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public AuditReportReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            switch(r0) {
                case 0: goto L34;
                case 10: goto L33;
                case 16: goto L29;
                case 24: goto L17;
                case 34: goto L16;
                case 42: goto L15;
                case 48: goto L14;
                case 56: goto L13;
                case 64: goto L12;
                case 74: goto L11;
                case 80: goto L10;
                case 88: goto L9;
                case 98: goto L8;
                case 104: goto L7;
                default: goto L5;
            };
        L7:
            this.audioDecode = r3.readBool();
            goto L2
        L8:
            this.ext = r3.readString();
            goto L2
        L9:
            this.reportType = r3.readInt32();
            goto L2
        L10:
            this.reportUid = r3.readInt64();
            goto L2
        L11:
            this.ip = r3.readString();
            goto L2
        L12:
            this.ssid = r3.readInt64();
            goto L2
        L13:
            this.sid = r3.readInt64();
            goto L2
        L14:
            this.uid = r3.readInt64();
            goto L2
        L15:
            this.content = r3.readString();
            goto L2
        L16:
            this.serial = r3.readString();
            goto L2
        L17:
            int r1 = r3.readInt32();
            if (r1 == 0) goto L28;
            if (r1 == 1) goto L28;
            if (r1 == 2) goto L28;
            if (r1 == 3) goto L28;
            if (r1 != 4) goto L2;
        L28:
            this.auditType = r1;
            goto L2
        L29:
            int r2 = r3.readInt32();
            switch(r2) {
                case 0: goto L32;
                case 1: goto L32;
                case 2: goto L32;
                case 3: goto L32;
                case 4: goto L32;
                case 5: goto L32;
                case 6: goto L32;
                case 7: goto L32;
                case 8: goto L32;
                case 9: goto L32;
                default: goto L2;
            };
        L32:
            this.auditChannel = r2;
            goto L2
        L33:
            this.appId = r3.readString();
            goto L2
        L34:
            return this;
        L5:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r7) throws IOException {
            if (this.appId.equals("") == true) goto L5;
            r7.writeString(1, this.appId);
        L5:
            int r0 = this.auditChannel;
            if (r0 == 0) goto L8;
            r7.writeInt32(2, r0);
        L8:
            int r1 = this.auditType;
            if (r1 == 0) goto L12;
            r7.writeInt32(3, r1);
        L12:
            if (this.serial.equals("") == true) goto L15;
            r7.writeString(4, this.serial);
        L15:
            if (this.content.equals("") == true) goto L17;
            r7.writeString(5, this.content);
        L17:
            long r2 = this.uid;
            if (r2 == 0) goto L20;
            r7.writeInt64(6, r2);
        L20:
            long r3 = this.sid;
            if (r3 == 0) goto L23;
            r7.writeInt64(7, r3);
        L23:
            long r4 = this.ssid;
            if (r4 == 0) goto L27;
            r7.writeInt64(8, r4);
        L27:
            if (this.ip.equals("") == true) goto L29;
            r7.writeString(9, this.ip);
        L29:
            long r5 = this.reportUid;
            if (r5 == 0) goto L32;
            r7.writeInt64(10, r5);
        L32:
            int r6 = this.reportType;
            if (r6 == 0) goto L36;
            r7.writeInt32(11, r6);
        L36:
            if (this.ext.equals("") == true) goto L38;
            r7.writeString(12, this.ext);
        L38:
            boolean r8 = this.audioDecode;
            if (r8 == false) goto L41;
            r7.writeBool(13, r8);
        L41:
            super.writeTo(r7);
        }
    }

    public static final class AuditReportResp extends h {
        private static volatile AuditReportResp[] _emptyArray;
        public int code;
        public String data;
        public boolean illegal;
        public String message;

        public AuditReportResp() {
            clear();
        }

        public static AuditReportResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new AuditReportResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static AuditReportResp parseFrom(a r1) throws IOException {
            return new AuditReportResp().mergeFrom(r1);
        }

        public static AuditReportResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (AuditReportResp) h.mergeFrom(new AuditReportResp(), r1);
        }

        public AuditReportResp clear() {
            this.code = 0;
            this.message = "";
            this.illegal = false;
            this.data = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            boolean r2 = this.illegal;
            if (r2 == false) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(3, r2);
        L12:
            if (this.data.equals("") == false) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeStringSize(4, this.data);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public AuditReportResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.illegal = r3.readBool();
            goto L2
        L11:
            if (r0 != 34) goto L13;
            this.data = r3.readString();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r4.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r4.writeString(2, this.message);
        L8:
            boolean r1 = this.illegal;
            if (r1 == false) goto L12;
            r4.writeBool(3, r1);
        L12:
            if (this.data.equals("") == true) goto L14;
            r4.writeString(4, this.data);
        L14:
            super.writeTo(r4);
        }
    }
}
