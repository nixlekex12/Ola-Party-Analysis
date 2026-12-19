package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.g;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfClientBase {

    public static final class ServicePayloadCompat extends h {
        private static volatile ServicePayloadCompat[] _emptyArray;
        public int code;
        public String message;
        public byte[] payload;
        public ServicePayloadHeader servicePayloadHeader;

        public ServicePayloadCompat() {
            clear();
        }

        public static ServicePayloadCompat[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ServicePayloadCompat[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ServicePayloadCompat parseFrom(a r1) throws IOException {
            return new ServicePayloadCompat().mergeFrom(r1);
        }

        public static ServicePayloadCompat parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ServicePayloadCompat) h.mergeFrom(new ServicePayloadCompat(), r1);
        }

        public ServicePayloadCompat clear() {
            this.code = 0;
            this.message = "";
            this.servicePayloadHeader = null;
            this.payload = k.EMPTY_BYTES;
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
            ServicePayloadHeader r2 = this.servicePayloadHeader;
            if (r2 == null) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        L12:
            if (Arrays.equals(this.payload, k.EMPTY_BYTES) == false) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeBytesSize(4, this.payload);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ServicePayloadCompat mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L22;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.servicePayloadHeader != null) goto L19;
            this.servicePayloadHeader = new ServicePayloadHeader();
        L19:
            r3.readMessage(this.servicePayloadHeader);
            goto L2
        L11:
            if (r0 != 34) goto L13;
            this.payload = r3.readBytes();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L22:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            ServicePayloadHeader r1 = this.servicePayloadHeader;
            if (r1 == null) goto L12;
            r3.writeMessage(3, r1);
        L12:
            if (Arrays.equals(this.payload, k.EMPTY_BYTES) == true) goto L14;
            r3.writeBytes(4, this.payload);
        L14:
            super.writeTo(r3);
        }
    }

    public static final class ServicePayloadHeader extends h {
        private static volatile ServicePayloadHeader[] _emptyArray;
        public String appid;
        public int castType;
        public Map<String, String> clientHeader;
        public String functionName;
        public long groupId;
        public String groupStr;
        public long groupType;
        public String serverName;
        public String traceid;
        public long uid;

        public ServicePayloadHeader() {
            clear();
        }

        public static ServicePayloadHeader[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ServicePayloadHeader[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ServicePayloadHeader parseFrom(a r1) throws IOException {
            return new ServicePayloadHeader().mergeFrom(r1);
        }

        public static ServicePayloadHeader parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ServicePayloadHeader) h.mergeFrom(new ServicePayloadHeader(), r1);
        }

        public ServicePayloadHeader clear() {
            this.appid = "";
            this.serverName = "";
            this.functionName = "";
            this.traceid = "";
            this.castType = 0;
            this.groupStr = "";
            this.groupType = 0;
            this.groupId = 0;
            this.uid = 0;
            this.clientHeader = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.appid.equals("") == true) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.appid);
        L6:
            if (this.serverName.equals("") == true) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.serverName);
        L9:
            if (this.functionName.equals("") == true) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.functionName);
        L12:
            if (this.traceid.equals("") == true) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(4, this.traceid);
        L14:
            int r1 = this.castType;
            if (r1 == 0) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(5, r1);
        L18:
            if (this.groupStr.equals("") == true) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(6, this.groupStr);
        L20:
            long r2 = this.groupType;
            if (r2 == 0) goto L23;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(7, r2);
        L23:
            long r3 = this.groupId;
            if (r3 == 0) goto L26;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(8, r3);
        L26:
            long r4 = this.uid;
            if (r4 == 0) goto L29;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(9, r4);
        L29:
            Map<String, String> r5 = this.clientHeader;
            if (r5 != null) goto L32;
            return r0;
        L32:
            return r0 + f.computeMapFieldSize(r5, 10, 9, 9);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ServicePayloadHeader mergeFrom(a r10) throws IOException {
            g.c r8 = g.getMapFactory();
        L3:
            int r0 = r10.readTag();
            switch(r0) {
                case 0: goto L18;
                case 10: goto L17;
                case 18: goto L16;
                case 26: goto L15;
                case 34: goto L14;
                case 40: goto L13;
                case 50: goto L12;
                case 56: goto L11;
                case 64: goto L10;
                case 72: goto L9;
                case 82: goto L8;
                default: goto L6;
            };
        L8:
            this.clientHeader = f.mergeMapEntry(r10, this.clientHeader, r8, 9, 9, null, 10, 18);
            goto L3
        L9:
            this.uid = r10.readInt64();
            goto L3
        L10:
            this.groupId = r10.readInt64();
            goto L3
        L11:
            this.groupType = r10.readInt64();
            goto L3
        L12:
            this.groupStr = r10.readString();
            goto L3
        L13:
            this.castType = r10.readInt32();
            goto L3
        L14:
            this.traceid = r10.readString();
            goto L3
        L15:
            this.functionName = r10.readString();
            goto L3
        L16:
            this.serverName = r10.readString();
            goto L3
        L17:
            this.appid = r10.readString();
            goto L3
        L18:
            return this;
        L6:
            if (k.parseUnknownField(r10, r0) == true) goto L3;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r7) throws IOException {
            if (this.appid.equals("") == true) goto L6;
            r7.writeString(1, this.appid);
        L6:
            if (this.serverName.equals("") == true) goto L9;
            r7.writeString(2, this.serverName);
        L9:
            if (this.functionName.equals("") == true) goto L12;
            r7.writeString(3, this.functionName);
        L12:
            if (this.traceid.equals("") == true) goto L14;
            r7.writeString(4, this.traceid);
        L14:
            int r0 = this.castType;
            if (r0 == 0) goto L18;
            r7.writeInt32(5, r0);
        L18:
            if (this.groupStr.equals("") == true) goto L20;
            r7.writeString(6, this.groupStr);
        L20:
            long r1 = this.groupType;
            if (r1 == 0) goto L23;
            r7.writeInt64(7, r1);
        L23:
            long r2 = this.groupId;
            if (r2 == 0) goto L26;
            r7.writeInt64(8, r2);
        L26:
            long r3 = this.uid;
            if (r3 == 0) goto L29;
            r7.writeInt64(9, r3);
        L29:
            Map<String, String> r4 = this.clientHeader;
            if (r4 == null) goto L32;
            f.serializeMapField(r7, r4, 10, 9, 9);
        L32:
            super.writeTo(r7);
        }
    }
}
