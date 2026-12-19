// This file is auto-generated. DO NOT EDIT!
package overrungl.openal;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("al")
@NullMarked
public interface ALExt {
    int AL_FORMAT_IMA_ADPCM_MONO16_EXT = 0x10000;
    int AL_FORMAT_IMA_ADPCM_STEREO16_EXT = 0x10001;
    int AL_FORMAT_WAVE_EXT = 0x10002;
    int AL_FORMAT_VORBIS_EXT = 0x10003;
    int AL_FORMAT_QUAD8_LOKI = 0x10004;
    int AL_FORMAT_QUAD16_LOKI = 0x10005;
    int AL_FORMAT_MONO_FLOAT32 = 0x10010;
    int AL_FORMAT_STEREO_FLOAT32 = 0x10011;
    int AL_FORMAT_MONO_DOUBLE_EXT = 0x10012;
    int AL_FORMAT_STEREO_DOUBLE_EXT = 0x10013;
    int AL_FORMAT_MONO_MULAW_EXT = 0x10014;
    int AL_FORMAT_STEREO_MULAW_EXT = 0x10015;
    int AL_FORMAT_MONO_ALAW_EXT = 0x10016;
    int AL_FORMAT_STEREO_ALAW_EXT = 0x10017;
    int ALC_CHAN_MAIN_LOKI = 0x500001;
    int ALC_CHAN_PCM_LOKI = 0x500002;
    int ALC_CHAN_CD_LOKI = 0x500003;
    int AL_FORMAT_QUAD8 = 0x1204;
    int AL_FORMAT_QUAD16 = 0x1205;
    int AL_FORMAT_QUAD32 = 0x1206;
    int AL_FORMAT_REAR8 = 0x1207;
    int AL_FORMAT_REAR16 = 0x1208;
    int AL_FORMAT_REAR32 = 0x1209;
    int AL_FORMAT_51CHN8 = 0x120A;
    int AL_FORMAT_51CHN16 = 0x120B;
    int AL_FORMAT_51CHN32 = 0x120C;
    int AL_FORMAT_61CHN8 = 0x120D;
    int AL_FORMAT_61CHN16 = 0x120E;
    int AL_FORMAT_61CHN32 = 0x120F;
    int AL_FORMAT_71CHN8 = 0x1210;
    int AL_FORMAT_71CHN16 = 0x1211;
    int AL_FORMAT_71CHN32 = 0x1212;
    int AL_FORMAT_MONO_MULAW = 0x10014;
    int AL_FORMAT_STEREO_MULAW = 0x10015;
    int AL_FORMAT_QUAD_MULAW = 0x10021;
    int AL_FORMAT_REAR_MULAW = 0x10022;
    int AL_FORMAT_51CHN_MULAW = 0x10023;
    int AL_FORMAT_61CHN_MULAW = 0x10024;
    int AL_FORMAT_71CHN_MULAW = 0x10025;
    int AL_FORMAT_MONO_IMA4 = 0x1300;
    int AL_FORMAT_STEREO_IMA4 = 0x1301;
    String ALC_EXT_EFX_NAME = "ALC_EXT_EFX";
    int ALC_EFX_MAJOR_VERSION = 0x20001;
    int ALC_EFX_MINOR_VERSION = 0x20002;
    int ALC_MAX_AUXILIARY_SENDS = 0x20003;
    int AL_METERS_PER_UNIT = 0x20004;
    int AL_DIRECT_FILTER = 0x20005;
    int AL_AUXILIARY_SEND_FILTER = 0x20006;
    int AL_AIR_ABSORPTION_FACTOR = 0x20007;
    int AL_ROOM_ROLLOFF_FACTOR = 0x20008;
    int AL_CONE_OUTER_GAINHF = 0x20009;
    int AL_DIRECT_FILTER_GAINHF_AUTO = 0x2000A;
    int AL_AUXILIARY_SEND_FILTER_GAIN_AUTO = 0x2000B;
    int AL_AUXILIARY_SEND_FILTER_GAINHF_AUTO = 0x2000C;
    int AL_REVERB_DENSITY = 0x0001;
    int AL_REVERB_DIFFUSION = 0x0002;
    int AL_REVERB_GAIN = 0x0003;
    int AL_REVERB_GAINHF = 0x0004;
    int AL_REVERB_DECAY_TIME = 0x0005;
    int AL_REVERB_DECAY_HFRATIO = 0x0006;
    int AL_REVERB_REFLECTIONS_GAIN = 0x0007;
    int AL_REVERB_REFLECTIONS_DELAY = 0x0008;
    int AL_REVERB_LATE_REVERB_GAIN = 0x0009;
    int AL_REVERB_LATE_REVERB_DELAY = 0x000A;
    int AL_REVERB_AIR_ABSORPTION_GAINHF = 0x000B;
    int AL_REVERB_ROOM_ROLLOFF_FACTOR = 0x000C;
    int AL_REVERB_DECAY_HFLIMIT = 0x000D;
    int AL_EAXREVERB_DENSITY = 0x0001;
    int AL_EAXREVERB_DIFFUSION = 0x0002;
    int AL_EAXREVERB_GAIN = 0x0003;
    int AL_EAXREVERB_GAINHF = 0x0004;
    int AL_EAXREVERB_GAINLF = 0x0005;
    int AL_EAXREVERB_DECAY_TIME = 0x0006;
    int AL_EAXREVERB_DECAY_HFRATIO = 0x0007;
    int AL_EAXREVERB_DECAY_LFRATIO = 0x0008;
    int AL_EAXREVERB_REFLECTIONS_GAIN = 0x0009;
    int AL_EAXREVERB_REFLECTIONS_DELAY = 0x000A;
    int AL_EAXREVERB_REFLECTIONS_PAN = 0x000B;
    int AL_EAXREVERB_LATE_REVERB_GAIN = 0x000C;
    int AL_EAXREVERB_LATE_REVERB_DELAY = 0x000D;
    int AL_EAXREVERB_LATE_REVERB_PAN = 0x000E;
    int AL_EAXREVERB_ECHO_TIME = 0x000F;
    int AL_EAXREVERB_ECHO_DEPTH = 0x0010;
    int AL_EAXREVERB_MODULATION_TIME = 0x0011;
    int AL_EAXREVERB_MODULATION_DEPTH = 0x0012;
    int AL_EAXREVERB_AIR_ABSORPTION_GAINHF = 0x0013;
    int AL_EAXREVERB_HFREFERENCE = 0x0014;
    int AL_EAXREVERB_LFREFERENCE = 0x0015;
    int AL_EAXREVERB_ROOM_ROLLOFF_FACTOR = 0x0016;
    int AL_EAXREVERB_DECAY_HFLIMIT = 0x0017;
    int AL_CHORUS_WAVEFORM = 0x0001;
    int AL_CHORUS_PHASE = 0x0002;
    int AL_CHORUS_RATE = 0x0003;
    int AL_CHORUS_DEPTH = 0x0004;
    int AL_CHORUS_FEEDBACK = 0x0005;
    int AL_CHORUS_DELAY = 0x0006;
    int AL_DISTORTION_EDGE = 0x0001;
    int AL_DISTORTION_GAIN = 0x0002;
    int AL_DISTORTION_LOWPASS_CUTOFF = 0x0003;
    int AL_DISTORTION_EQCENTER = 0x0004;
    int AL_DISTORTION_EQBANDWIDTH = 0x0005;
    int AL_ECHO_DELAY = 0x0001;
    int AL_ECHO_LRDELAY = 0x0002;
    int AL_ECHO_DAMPING = 0x0003;
    int AL_ECHO_FEEDBACK = 0x0004;
    int AL_ECHO_SPREAD = 0x0005;
    int AL_FLANGER_WAVEFORM = 0x0001;
    int AL_FLANGER_PHASE = 0x0002;
    int AL_FLANGER_RATE = 0x0003;
    int AL_FLANGER_DEPTH = 0x0004;
    int AL_FLANGER_FEEDBACK = 0x0005;
    int AL_FLANGER_DELAY = 0x0006;
    int AL_FREQUENCY_SHIFTER_FREQUENCY = 0x0001;
    int AL_FREQUENCY_SHIFTER_LEFT_DIRECTION = 0x0002;
    int AL_FREQUENCY_SHIFTER_RIGHT_DIRECTION = 0x0003;
    int AL_VOCAL_MORPHER_PHONEMEA = 0x0001;
    int AL_VOCAL_MORPHER_PHONEMEA_COARSE_TUNING = 0x0002;
    int AL_VOCAL_MORPHER_PHONEMEB = 0x0003;
    int AL_VOCAL_MORPHER_PHONEMEB_COARSE_TUNING = 0x0004;
    int AL_VOCAL_MORPHER_WAVEFORM = 0x0005;
    int AL_VOCAL_MORPHER_RATE = 0x0006;
    int AL_PITCH_SHIFTER_COARSE_TUNE = 0x0001;
    int AL_PITCH_SHIFTER_FINE_TUNE = 0x0002;
    int AL_RING_MODULATOR_FREQUENCY = 0x0001;
    int AL_RING_MODULATOR_HIGHPASS_CUTOFF = 0x0002;
    int AL_RING_MODULATOR_WAVEFORM = 0x0003;
    int AL_AUTOWAH_ATTACK_TIME = 0x0001;
    int AL_AUTOWAH_RELEASE_TIME = 0x0002;
    int AL_AUTOWAH_RESONANCE = 0x0003;
    int AL_AUTOWAH_PEAK_GAIN = 0x0004;
    int AL_COMPRESSOR_ONOFF = 0x0001;
    int AL_EQUALIZER_LOW_GAIN = 0x0001;
    int AL_EQUALIZER_LOW_CUTOFF = 0x0002;
    int AL_EQUALIZER_MID1_GAIN = 0x0003;
    int AL_EQUALIZER_MID1_CENTER = 0x0004;
    int AL_EQUALIZER_MID1_WIDTH = 0x0005;
    int AL_EQUALIZER_MID2_GAIN = 0x0006;
    int AL_EQUALIZER_MID2_CENTER = 0x0007;
    int AL_EQUALIZER_MID2_WIDTH = 0x0008;
    int AL_EQUALIZER_HIGH_GAIN = 0x0009;
    int AL_EQUALIZER_HIGH_CUTOFF = 0x000A;
    int AL_EFFECT_FIRST_PARAMETER = 0x0000;
    int AL_EFFECT_LAST_PARAMETER = 0x8000;
    int AL_EFFECT_TYPE = 0x8001;
    int AL_EFFECT_NULL = 0x0000;
    int AL_EFFECT_REVERB = 0x0001;
    int AL_EFFECT_CHORUS = 0x0002;
    int AL_EFFECT_DISTORTION = 0x0003;
    int AL_EFFECT_ECHO = 0x0004;
    int AL_EFFECT_FLANGER = 0x0005;
    int AL_EFFECT_FREQUENCY_SHIFTER = 0x0006;
    int AL_EFFECT_VOCAL_MORPHER = 0x0007;
    int AL_EFFECT_PITCH_SHIFTER = 0x0008;
    int AL_EFFECT_RING_MODULATOR = 0x0009;
    int AL_EFFECT_AUTOWAH = 0x000A;
    int AL_EFFECT_COMPRESSOR = 0x000B;
    int AL_EFFECT_EQUALIZER = 0x000C;
    int AL_EFFECT_EAXREVERB = 0x8000;
    int AL_EFFECTSLOT_EFFECT = 0x0001;
    int AL_EFFECTSLOT_GAIN = 0x0002;
    int AL_EFFECTSLOT_AUXILIARY_SEND_AUTO = 0x0003;
    int AL_EFFECTSLOT_NULL = 0x0000;
    int AL_LOWPASS_GAIN = 0x0001;
    int AL_LOWPASS_GAINHF = 0x0002;
    int AL_HIGHPASS_GAIN = 0x0001;
    int AL_HIGHPASS_GAINLF = 0x0002;
    int AL_BANDPASS_GAIN = 0x0001;
    int AL_BANDPASS_GAINLF = 0x0002;
    int AL_BANDPASS_GAINHF = 0x0003;
    int AL_FILTER_FIRST_PARAMETER = 0x0000;
    int AL_FILTER_LAST_PARAMETER = 0x8000;
    int AL_FILTER_TYPE = 0x8001;
    int AL_FILTER_NULL = 0x0000;
    int AL_FILTER_LOWPASS = 0x0001;
    int AL_FILTER_HIGHPASS = 0x0002;
    int AL_FILTER_BANDPASS = 0x0003;
    float AL_LOWPASS_MIN_GAIN = (0.0f);
    float AL_LOWPASS_MAX_GAIN = (1.0f);
    float AL_LOWPASS_DEFAULT_GAIN = (1.0f);
    float AL_LOWPASS_MIN_GAINHF = (0.0f);
    float AL_LOWPASS_MAX_GAINHF = (1.0f);
    float AL_LOWPASS_DEFAULT_GAINHF = (1.0f);
    float AL_HIGHPASS_MIN_GAIN = (0.0f);
    float AL_HIGHPASS_MAX_GAIN = (1.0f);
    float AL_HIGHPASS_DEFAULT_GAIN = (1.0f);
    float AL_HIGHPASS_MIN_GAINLF = (0.0f);
    float AL_HIGHPASS_MAX_GAINLF = (1.0f);
    float AL_HIGHPASS_DEFAULT_GAINLF = (1.0f);
    float AL_BANDPASS_MIN_GAIN = (0.0f);
    float AL_BANDPASS_MAX_GAIN = (1.0f);
    float AL_BANDPASS_DEFAULT_GAIN = (1.0f);
    float AL_BANDPASS_MIN_GAINHF = (0.0f);
    float AL_BANDPASS_MAX_GAINHF = (1.0f);
    float AL_BANDPASS_DEFAULT_GAINHF = (1.0f);
    float AL_BANDPASS_MIN_GAINLF = (0.0f);
    float AL_BANDPASS_MAX_GAINLF = (1.0f);
    float AL_BANDPASS_DEFAULT_GAINLF = (1.0f);
    float AL_REVERB_MIN_DENSITY = (0.0f);
    float AL_REVERB_MAX_DENSITY = (1.0f);
    float AL_REVERB_DEFAULT_DENSITY = (1.0f);
    float AL_REVERB_MIN_DIFFUSION = (0.0f);
    float AL_REVERB_MAX_DIFFUSION = (1.0f);
    float AL_REVERB_DEFAULT_DIFFUSION = (1.0f);
    float AL_REVERB_MIN_GAIN = (0.0f);
    float AL_REVERB_MAX_GAIN = (1.0f);
    float AL_REVERB_DEFAULT_GAIN = (0.32f);
    float AL_REVERB_MIN_GAINHF = (0.0f);
    float AL_REVERB_MAX_GAINHF = (1.0f);
    float AL_REVERB_DEFAULT_GAINHF = (0.89f);
    float AL_REVERB_MIN_DECAY_TIME = (0.1f);
    float AL_REVERB_MAX_DECAY_TIME = (20.0f);
    float AL_REVERB_DEFAULT_DECAY_TIME = (1.49f);
    float AL_REVERB_MIN_DECAY_HFRATIO = (0.1f);
    float AL_REVERB_MAX_DECAY_HFRATIO = (2.0f);
    float AL_REVERB_DEFAULT_DECAY_HFRATIO = (0.83f);
    float AL_REVERB_MIN_REFLECTIONS_GAIN = (0.0f);
    float AL_REVERB_MAX_REFLECTIONS_GAIN = (3.16f);
    float AL_REVERB_DEFAULT_REFLECTIONS_GAIN = (0.05f);
    float AL_REVERB_MIN_REFLECTIONS_DELAY = (0.0f);
    float AL_REVERB_MAX_REFLECTIONS_DELAY = (0.3f);
    float AL_REVERB_DEFAULT_REFLECTIONS_DELAY = (0.007f);
    float AL_REVERB_MIN_LATE_REVERB_GAIN = (0.0f);
    float AL_REVERB_MAX_LATE_REVERB_GAIN = (10.0f);
    float AL_REVERB_DEFAULT_LATE_REVERB_GAIN = (1.26f);
    float AL_REVERB_MIN_LATE_REVERB_DELAY = (0.0f);
    float AL_REVERB_MAX_LATE_REVERB_DELAY = (0.1f);
    float AL_REVERB_DEFAULT_LATE_REVERB_DELAY = (0.011f);
    float AL_REVERB_MIN_AIR_ABSORPTION_GAINHF = (0.892f);
    float AL_REVERB_MAX_AIR_ABSORPTION_GAINHF = (1.0f);
    float AL_REVERB_DEFAULT_AIR_ABSORPTION_GAINHF = (0.994f);
    float AL_REVERB_MIN_ROOM_ROLLOFF_FACTOR = (0.0f);
    float AL_REVERB_MAX_ROOM_ROLLOFF_FACTOR = (10.0f);
    float AL_REVERB_DEFAULT_ROOM_ROLLOFF_FACTOR = (0.0f);
    int AL_REVERB_MIN_DECAY_HFLIMIT = AL.AL_FALSE;
    int AL_REVERB_MAX_DECAY_HFLIMIT = AL.AL_TRUE;
    int AL_REVERB_DEFAULT_DECAY_HFLIMIT = AL.AL_TRUE;
    float AL_EAXREVERB_MIN_DENSITY = (0.0f);
    float AL_EAXREVERB_MAX_DENSITY = (1.0f);
    float AL_EAXREVERB_DEFAULT_DENSITY = (1.0f);
    float AL_EAXREVERB_MIN_DIFFUSION = (0.0f);
    float AL_EAXREVERB_MAX_DIFFUSION = (1.0f);
    float AL_EAXREVERB_DEFAULT_DIFFUSION = (1.0f);
    float AL_EAXREVERB_MIN_GAIN = (0.0f);
    float AL_EAXREVERB_MAX_GAIN = (1.0f);
    float AL_EAXREVERB_DEFAULT_GAIN = (0.32f);
    float AL_EAXREVERB_MIN_GAINHF = (0.0f);
    float AL_EAXREVERB_MAX_GAINHF = (1.0f);
    float AL_EAXREVERB_DEFAULT_GAINHF = (0.89f);
    float AL_EAXREVERB_MIN_GAINLF = (0.0f);
    float AL_EAXREVERB_MAX_GAINLF = (1.0f);
    float AL_EAXREVERB_DEFAULT_GAINLF = (1.0f);
    float AL_EAXREVERB_MIN_DECAY_TIME = (0.1f);
    float AL_EAXREVERB_MAX_DECAY_TIME = (20.0f);
    float AL_EAXREVERB_DEFAULT_DECAY_TIME = (1.49f);
    float AL_EAXREVERB_MIN_DECAY_HFRATIO = (0.1f);
    float AL_EAXREVERB_MAX_DECAY_HFRATIO = (2.0f);
    float AL_EAXREVERB_DEFAULT_DECAY_HFRATIO = (0.83f);
    float AL_EAXREVERB_MIN_DECAY_LFRATIO = (0.1f);
    float AL_EAXREVERB_MAX_DECAY_LFRATIO = (2.0f);
    float AL_EAXREVERB_DEFAULT_DECAY_LFRATIO = (1.0f);
    float AL_EAXREVERB_MIN_REFLECTIONS_GAIN = (0.0f);
    float AL_EAXREVERB_MAX_REFLECTIONS_GAIN = (3.16f);
    float AL_EAXREVERB_DEFAULT_REFLECTIONS_GAIN = (0.05f);
    float AL_EAXREVERB_MIN_REFLECTIONS_DELAY = (0.0f);
    float AL_EAXREVERB_MAX_REFLECTIONS_DELAY = (0.3f);
    float AL_EAXREVERB_DEFAULT_REFLECTIONS_DELAY = (0.007f);
    float AL_EAXREVERB_DEFAULT_REFLECTIONS_PAN_XYZ = (0.0f);
    float AL_EAXREVERB_MIN_LATE_REVERB_GAIN = (0.0f);
    float AL_EAXREVERB_MAX_LATE_REVERB_GAIN = (10.0f);
    float AL_EAXREVERB_DEFAULT_LATE_REVERB_GAIN = (1.26f);
    float AL_EAXREVERB_MIN_LATE_REVERB_DELAY = (0.0f);
    float AL_EAXREVERB_MAX_LATE_REVERB_DELAY = (0.1f);
    float AL_EAXREVERB_DEFAULT_LATE_REVERB_DELAY = (0.011f);
    float AL_EAXREVERB_DEFAULT_LATE_REVERB_PAN_XYZ = (0.0f);
    float AL_EAXREVERB_MIN_ECHO_TIME = (0.075f);
    float AL_EAXREVERB_MAX_ECHO_TIME = (0.25f);
    float AL_EAXREVERB_DEFAULT_ECHO_TIME = (0.25f);
    float AL_EAXREVERB_MIN_ECHO_DEPTH = (0.0f);
    float AL_EAXREVERB_MAX_ECHO_DEPTH = (1.0f);
    float AL_EAXREVERB_DEFAULT_ECHO_DEPTH = (0.0f);
    float AL_EAXREVERB_MIN_MODULATION_TIME = (0.04f);
    float AL_EAXREVERB_MAX_MODULATION_TIME = (4.0f);
    float AL_EAXREVERB_DEFAULT_MODULATION_TIME = (0.25f);
    float AL_EAXREVERB_MIN_MODULATION_DEPTH = (0.0f);
    float AL_EAXREVERB_MAX_MODULATION_DEPTH = (1.0f);
    float AL_EAXREVERB_DEFAULT_MODULATION_DEPTH = (0.0f);
    float AL_EAXREVERB_MIN_AIR_ABSORPTION_GAINHF = (0.892f);
    float AL_EAXREVERB_MAX_AIR_ABSORPTION_GAINHF = (1.0f);
    float AL_EAXREVERB_DEFAULT_AIR_ABSORPTION_GAINHF = (0.994f);
    float AL_EAXREVERB_MIN_HFREFERENCE = (1000.0f);
    float AL_EAXREVERB_MAX_HFREFERENCE = (20000.0f);
    float AL_EAXREVERB_DEFAULT_HFREFERENCE = (5000.0f);
    float AL_EAXREVERB_MIN_LFREFERENCE = (20.0f);
    float AL_EAXREVERB_MAX_LFREFERENCE = (1000.0f);
    float AL_EAXREVERB_DEFAULT_LFREFERENCE = (250.0f);
    float AL_EAXREVERB_MIN_ROOM_ROLLOFF_FACTOR = (0.0f);
    float AL_EAXREVERB_MAX_ROOM_ROLLOFF_FACTOR = (10.0f);
    float AL_EAXREVERB_DEFAULT_ROOM_ROLLOFF_FACTOR = (0.0f);
    int AL_EAXREVERB_MIN_DECAY_HFLIMIT = AL.AL_FALSE;
    int AL_EAXREVERB_MAX_DECAY_HFLIMIT = AL.AL_TRUE;
    int AL_EAXREVERB_DEFAULT_DECAY_HFLIMIT = AL.AL_TRUE;
    int AL_CHORUS_WAVEFORM_SINUSOID = (0);
    int AL_CHORUS_WAVEFORM_TRIANGLE = (1);
    int AL_CHORUS_MIN_WAVEFORM = (0);
    int AL_CHORUS_MAX_WAVEFORM = (1);
    int AL_CHORUS_DEFAULT_WAVEFORM = (1);
    int AL_CHORUS_MIN_PHASE = (-180);
    int AL_CHORUS_MAX_PHASE = (180);
    int AL_CHORUS_DEFAULT_PHASE = (90);
    float AL_CHORUS_MIN_RATE = (0.0f);
    float AL_CHORUS_MAX_RATE = (10.0f);
    float AL_CHORUS_DEFAULT_RATE = (1.1f);
    float AL_CHORUS_MIN_DEPTH = (0.0f);
    float AL_CHORUS_MAX_DEPTH = (1.0f);
    float AL_CHORUS_DEFAULT_DEPTH = (0.1f);
    float AL_CHORUS_MIN_FEEDBACK = (-1.0f);
    float AL_CHORUS_MAX_FEEDBACK = (1.0f);
    float AL_CHORUS_DEFAULT_FEEDBACK = (0.25f);
    float AL_CHORUS_MIN_DELAY = (0.0f);
    float AL_CHORUS_MAX_DELAY = (0.016f);
    float AL_CHORUS_DEFAULT_DELAY = (0.016f);
    float AL_DISTORTION_MIN_EDGE = (0.0f);
    float AL_DISTORTION_MAX_EDGE = (1.0f);
    float AL_DISTORTION_DEFAULT_EDGE = (0.2f);
    float AL_DISTORTION_MIN_GAIN = (0.01f);
    float AL_DISTORTION_MAX_GAIN = (1.0f);
    float AL_DISTORTION_DEFAULT_GAIN = (0.05f);
    float AL_DISTORTION_MIN_LOWPASS_CUTOFF = (80.0f);
    float AL_DISTORTION_MAX_LOWPASS_CUTOFF = (24000.0f);
    float AL_DISTORTION_DEFAULT_LOWPASS_CUTOFF = (8000.0f);
    float AL_DISTORTION_MIN_EQCENTER = (80.0f);
    float AL_DISTORTION_MAX_EQCENTER = (24000.0f);
    float AL_DISTORTION_DEFAULT_EQCENTER = (3600.0f);
    float AL_DISTORTION_MIN_EQBANDWIDTH = (80.0f);
    float AL_DISTORTION_MAX_EQBANDWIDTH = (24000.0f);
    float AL_DISTORTION_DEFAULT_EQBANDWIDTH = (3600.0f);
    float AL_ECHO_MIN_DELAY = (0.0f);
    float AL_ECHO_MAX_DELAY = (0.207f);
    float AL_ECHO_DEFAULT_DELAY = (0.1f);
    float AL_ECHO_MIN_LRDELAY = (0.0f);
    float AL_ECHO_MAX_LRDELAY = (0.404f);
    float AL_ECHO_DEFAULT_LRDELAY = (0.1f);
    float AL_ECHO_MIN_DAMPING = (0.0f);
    float AL_ECHO_MAX_DAMPING = (0.99f);
    float AL_ECHO_DEFAULT_DAMPING = (0.5f);
    float AL_ECHO_MIN_FEEDBACK = (0.0f);
    float AL_ECHO_MAX_FEEDBACK = (1.0f);
    float AL_ECHO_DEFAULT_FEEDBACK = (0.5f);
    float AL_ECHO_MIN_SPREAD = (-1.0f);
    float AL_ECHO_MAX_SPREAD = (1.0f);
    float AL_ECHO_DEFAULT_SPREAD = (-1.0f);
    int AL_FLANGER_WAVEFORM_SINUSOID = (0);
    int AL_FLANGER_WAVEFORM_TRIANGLE = (1);
    int AL_FLANGER_MIN_WAVEFORM = (0);
    int AL_FLANGER_MAX_WAVEFORM = (1);
    int AL_FLANGER_DEFAULT_WAVEFORM = (1);
    int AL_FLANGER_MIN_PHASE = (-180);
    int AL_FLANGER_MAX_PHASE = (180);
    int AL_FLANGER_DEFAULT_PHASE = (0);
    float AL_FLANGER_MIN_RATE = (0.0f);
    float AL_FLANGER_MAX_RATE = (10.0f);
    float AL_FLANGER_DEFAULT_RATE = (0.27f);
    float AL_FLANGER_MIN_DEPTH = (0.0f);
    float AL_FLANGER_MAX_DEPTH = (1.0f);
    float AL_FLANGER_DEFAULT_DEPTH = (1.0f);
    float AL_FLANGER_MIN_FEEDBACK = (-1.0f);
    float AL_FLANGER_MAX_FEEDBACK = (1.0f);
    float AL_FLANGER_DEFAULT_FEEDBACK = (-0.5f);
    float AL_FLANGER_MIN_DELAY = (0.0f);
    float AL_FLANGER_MAX_DELAY = (0.004f);
    float AL_FLANGER_DEFAULT_DELAY = (0.002f);
    float AL_FREQUENCY_SHIFTER_MIN_FREQUENCY = (0.0f);
    float AL_FREQUENCY_SHIFTER_MAX_FREQUENCY = (24000.0f);
    float AL_FREQUENCY_SHIFTER_DEFAULT_FREQUENCY = (0.0f);
    int AL_FREQUENCY_SHIFTER_MIN_LEFT_DIRECTION = (0);
    int AL_FREQUENCY_SHIFTER_MAX_LEFT_DIRECTION = (2);
    int AL_FREQUENCY_SHIFTER_DEFAULT_LEFT_DIRECTION = (0);
    int AL_FREQUENCY_SHIFTER_DIRECTION_DOWN = (0);
    int AL_FREQUENCY_SHIFTER_DIRECTION_UP = (1);
    int AL_FREQUENCY_SHIFTER_DIRECTION_OFF = (2);
    int AL_FREQUENCY_SHIFTER_MIN_RIGHT_DIRECTION = (0);
    int AL_FREQUENCY_SHIFTER_MAX_RIGHT_DIRECTION = (2);
    int AL_FREQUENCY_SHIFTER_DEFAULT_RIGHT_DIRECTION = (0);
    int AL_VOCAL_MORPHER_MIN_PHONEMEA = (0);
    int AL_VOCAL_MORPHER_MAX_PHONEMEA = (29);
    int AL_VOCAL_MORPHER_DEFAULT_PHONEMEA = (0);
    int AL_VOCAL_MORPHER_MIN_PHONEMEA_COARSE_TUNING = (-24);
    int AL_VOCAL_MORPHER_MAX_PHONEMEA_COARSE_TUNING = (24);
    int AL_VOCAL_MORPHER_DEFAULT_PHONEMEA_COARSE_TUNING = (0);
    int AL_VOCAL_MORPHER_MIN_PHONEMEB = (0);
    int AL_VOCAL_MORPHER_MAX_PHONEMEB = (29);
    int AL_VOCAL_MORPHER_DEFAULT_PHONEMEB = (10);
    int AL_VOCAL_MORPHER_MIN_PHONEMEB_COARSE_TUNING = (-24);
    int AL_VOCAL_MORPHER_MAX_PHONEMEB_COARSE_TUNING = (24);
    int AL_VOCAL_MORPHER_DEFAULT_PHONEMEB_COARSE_TUNING = (0);
    int AL_VOCAL_MORPHER_PHONEME_A = (0);
    int AL_VOCAL_MORPHER_PHONEME_E = (1);
    int AL_VOCAL_MORPHER_PHONEME_I = (2);
    int AL_VOCAL_MORPHER_PHONEME_O = (3);
    int AL_VOCAL_MORPHER_PHONEME_U = (4);
    int AL_VOCAL_MORPHER_PHONEME_AA = (5);
    int AL_VOCAL_MORPHER_PHONEME_AE = (6);
    int AL_VOCAL_MORPHER_PHONEME_AH = (7);
    int AL_VOCAL_MORPHER_PHONEME_AO = (8);
    int AL_VOCAL_MORPHER_PHONEME_EH = (9);
    int AL_VOCAL_MORPHER_PHONEME_ER = (10);
    int AL_VOCAL_MORPHER_PHONEME_IH = (11);
    int AL_VOCAL_MORPHER_PHONEME_IY = (12);
    int AL_VOCAL_MORPHER_PHONEME_UH = (13);
    int AL_VOCAL_MORPHER_PHONEME_UW = (14);
    int AL_VOCAL_MORPHER_PHONEME_B = (15);
    int AL_VOCAL_MORPHER_PHONEME_D = (16);
    int AL_VOCAL_MORPHER_PHONEME_F = (17);
    int AL_VOCAL_MORPHER_PHONEME_G = (18);
    int AL_VOCAL_MORPHER_PHONEME_J = (19);
    int AL_VOCAL_MORPHER_PHONEME_K = (20);
    int AL_VOCAL_MORPHER_PHONEME_L = (21);
    int AL_VOCAL_MORPHER_PHONEME_M = (22);
    int AL_VOCAL_MORPHER_PHONEME_N = (23);
    int AL_VOCAL_MORPHER_PHONEME_P = (24);
    int AL_VOCAL_MORPHER_PHONEME_R = (25);
    int AL_VOCAL_MORPHER_PHONEME_S = (26);
    int AL_VOCAL_MORPHER_PHONEME_T = (27);
    int AL_VOCAL_MORPHER_PHONEME_V = (28);
    int AL_VOCAL_MORPHER_PHONEME_Z = (29);
    int AL_VOCAL_MORPHER_WAVEFORM_SINUSOID = (0);
    int AL_VOCAL_MORPHER_WAVEFORM_TRIANGLE = (1);
    int AL_VOCAL_MORPHER_WAVEFORM_SAWTOOTH = (2);
    int AL_VOCAL_MORPHER_MIN_WAVEFORM = (0);
    int AL_VOCAL_MORPHER_MAX_WAVEFORM = (2);
    int AL_VOCAL_MORPHER_DEFAULT_WAVEFORM = (0);
    float AL_VOCAL_MORPHER_MIN_RATE = (0.0f);
    float AL_VOCAL_MORPHER_MAX_RATE = (10.0f);
    float AL_VOCAL_MORPHER_DEFAULT_RATE = (1.41f);
    int AL_PITCH_SHIFTER_MIN_COARSE_TUNE = (-12);
    int AL_PITCH_SHIFTER_MAX_COARSE_TUNE = (12);
    int AL_PITCH_SHIFTER_DEFAULT_COARSE_TUNE = (12);
    int AL_PITCH_SHIFTER_MIN_FINE_TUNE = (-50);
    int AL_PITCH_SHIFTER_MAX_FINE_TUNE = (50);
    int AL_PITCH_SHIFTER_DEFAULT_FINE_TUNE = (0);
    float AL_RING_MODULATOR_MIN_FREQUENCY = (0.0f);
    float AL_RING_MODULATOR_MAX_FREQUENCY = (8000.0f);
    float AL_RING_MODULATOR_DEFAULT_FREQUENCY = (440.0f);
    float AL_RING_MODULATOR_MIN_HIGHPASS_CUTOFF = (0.0f);
    float AL_RING_MODULATOR_MAX_HIGHPASS_CUTOFF = (24000.0f);
    float AL_RING_MODULATOR_DEFAULT_HIGHPASS_CUTOFF = (800.0f);
    int AL_RING_MODULATOR_SINUSOID = (0);
    int AL_RING_MODULATOR_SAWTOOTH = (1);
    int AL_RING_MODULATOR_SQUARE = (2);
    int AL_RING_MODULATOR_MIN_WAVEFORM = (0);
    int AL_RING_MODULATOR_MAX_WAVEFORM = (2);
    int AL_RING_MODULATOR_DEFAULT_WAVEFORM = (0);
    float AL_AUTOWAH_MIN_ATTACK_TIME = (0.0001f);
    float AL_AUTOWAH_MAX_ATTACK_TIME = (1.0f);
    float AL_AUTOWAH_DEFAULT_ATTACK_TIME = (0.06f);
    float AL_AUTOWAH_MIN_RELEASE_TIME = (0.0001f);
    float AL_AUTOWAH_MAX_RELEASE_TIME = (1.0f);
    float AL_AUTOWAH_DEFAULT_RELEASE_TIME = (0.06f);
    float AL_AUTOWAH_MIN_RESONANCE = (2.0f);
    float AL_AUTOWAH_MAX_RESONANCE = (1000.0f);
    float AL_AUTOWAH_DEFAULT_RESONANCE = (1000.0f);
    float AL_AUTOWAH_MIN_PEAK_GAIN = (0.00003f);
    float AL_AUTOWAH_MAX_PEAK_GAIN = (31621.0f);
    float AL_AUTOWAH_DEFAULT_PEAK_GAIN = (11.22f);
    int AL_COMPRESSOR_MIN_ONOFF = (0);
    int AL_COMPRESSOR_MAX_ONOFF = (1);
    int AL_COMPRESSOR_DEFAULT_ONOFF = (1);
    float AL_EQUALIZER_MIN_LOW_GAIN = (0.126f);
    float AL_EQUALIZER_MAX_LOW_GAIN = (7.943f);
    float AL_EQUALIZER_DEFAULT_LOW_GAIN = (1.0f);
    float AL_EQUALIZER_MIN_LOW_CUTOFF = (50.0f);
    float AL_EQUALIZER_MAX_LOW_CUTOFF = (800.0f);
    float AL_EQUALIZER_DEFAULT_LOW_CUTOFF = (200.0f);
    float AL_EQUALIZER_MIN_MID1_GAIN = (0.126f);
    float AL_EQUALIZER_MAX_MID1_GAIN = (7.943f);
    float AL_EQUALIZER_DEFAULT_MID1_GAIN = (1.0f);
    float AL_EQUALIZER_MIN_MID1_CENTER = (200.0f);
    float AL_EQUALIZER_MAX_MID1_CENTER = (3000.0f);
    float AL_EQUALIZER_DEFAULT_MID1_CENTER = (500.0f);
    float AL_EQUALIZER_MIN_MID1_WIDTH = (0.01f);
    float AL_EQUALIZER_MAX_MID1_WIDTH = (1.0f);
    float AL_EQUALIZER_DEFAULT_MID1_WIDTH = (1.0f);
    float AL_EQUALIZER_MIN_MID2_GAIN = (0.126f);
    float AL_EQUALIZER_MAX_MID2_GAIN = (7.943f);
    float AL_EQUALIZER_DEFAULT_MID2_GAIN = (1.0f);
    float AL_EQUALIZER_MIN_MID2_CENTER = (1000.0f);
    float AL_EQUALIZER_MAX_MID2_CENTER = (8000.0f);
    float AL_EQUALIZER_DEFAULT_MID2_CENTER = (3000.0f);
    float AL_EQUALIZER_MIN_MID2_WIDTH = (0.01f);
    float AL_EQUALIZER_MAX_MID2_WIDTH = (1.0f);
    float AL_EQUALIZER_DEFAULT_MID2_WIDTH = (1.0f);
    float AL_EQUALIZER_MIN_HIGH_GAIN = (0.126f);
    float AL_EQUALIZER_MAX_HIGH_GAIN = (7.943f);
    float AL_EQUALIZER_DEFAULT_HIGH_GAIN = (1.0f);
    float AL_EQUALIZER_MIN_HIGH_CUTOFF = (4000.0f);
    float AL_EQUALIZER_MAX_HIGH_CUTOFF = (16000.0f);
    float AL_EQUALIZER_DEFAULT_HIGH_CUTOFF = (6000.0f);
    float AL_MIN_AIR_ABSORPTION_FACTOR = (0.0f);
    float AL_MAX_AIR_ABSORPTION_FACTOR = (10.0f);
    float AL_DEFAULT_AIR_ABSORPTION_FACTOR = (0.0f);
    float AL_MIN_ROOM_ROLLOFF_FACTOR = (0.0f);
    float AL_MAX_ROOM_ROLLOFF_FACTOR = (10.0f);
    float AL_DEFAULT_ROOM_ROLLOFF_FACTOR = (0.0f);
    float AL_MIN_CONE_OUTER_GAINHF = (0.0f);
    float AL_MAX_CONE_OUTER_GAINHF = (1.0f);
    float AL_DEFAULT_CONE_OUTER_GAINHF = (1.0f);
    int AL_MIN_DIRECT_FILTER_GAINHF_AUTO = AL.AL_FALSE;
    int AL_MAX_DIRECT_FILTER_GAINHF_AUTO = AL.AL_TRUE;
    int AL_DEFAULT_DIRECT_FILTER_GAINHF_AUTO = AL.AL_TRUE;
    int AL_MIN_AUXILIARY_SEND_FILTER_GAIN_AUTO = AL.AL_FALSE;
    int AL_MAX_AUXILIARY_SEND_FILTER_GAIN_AUTO = AL.AL_TRUE;
    int AL_DEFAULT_AUXILIARY_SEND_FILTER_GAIN_AUTO = AL.AL_TRUE;
    int AL_MIN_AUXILIARY_SEND_FILTER_GAINHF_AUTO = AL.AL_FALSE;
    int AL_MAX_AUXILIARY_SEND_FILTER_GAINHF_AUTO = AL.AL_TRUE;
    int AL_DEFAULT_AUXILIARY_SEND_FILTER_GAINHF_AUTO = AL.AL_TRUE;
    float AL_MIN_METERS_PER_UNIT = Float.MIN_VALUE;
    float AL_MAX_METERS_PER_UNIT = Float.MAX_VALUE;
    float AL_DEFAULT_METERS_PER_UNIT = (1.0f);
    int ALC_CONNECTED = 0x313;
    int AL_SOURCE_DISTANCE_MODEL = 0x200;
    int AL_BYTE_RW_OFFSETS_SOFT = 0x1031;
    int AL_SAMPLE_RW_OFFSETS_SOFT = 0x1032;
    int AL_LOOP_POINTS_SOFT = 0x2015;
    String AL_EXT_FOLDBACK_NAME = "AL_EXT_FOLDBACK";
    int AL_FOLDBACK_EVENT_BLOCK = 0x4112;
    int AL_FOLDBACK_EVENT_START = 0x4111;
    int AL_FOLDBACK_EVENT_STOP = 0x4113;
    int AL_FOLDBACK_MODE_MONO = 0x4101;
    int AL_FOLDBACK_MODE_STEREO = 0x4102;
    int AL_DEDICATED_GAIN = 0x0001;
    int AL_EFFECT_DEDICATED_DIALOGUE = 0x9001;
    int AL_EFFECT_DEDICATED_LOW_FREQUENCY_EFFECT = 0x9000;
    int AL_MONO_SOFT = 0x1500;
    int AL_STEREO_SOFT = 0x1501;
    int AL_REAR_SOFT = 0x1502;
    int AL_QUAD_SOFT = 0x1503;
    int AL_5POINT1_SOFT = 0x1504;
    int AL_6POINT1_SOFT = 0x1505;
    int AL_7POINT1_SOFT = 0x1506;
    int AL_BYTE_SOFT = 0x1400;
    int AL_UNSIGNED_BYTE_SOFT = 0x1401;
    int AL_SHORT_SOFT = 0x1402;
    int AL_UNSIGNED_SHORT_SOFT = 0x1403;
    int AL_INT_SOFT = 0x1404;
    int AL_UNSIGNED_INT_SOFT = 0x1405;
    int AL_FLOAT_SOFT = 0x1406;
    int AL_DOUBLE_SOFT = 0x1407;
    int AL_BYTE3_SOFT = 0x1408;
    int AL_UNSIGNED_BYTE3_SOFT = 0x1409;
    int AL_MONO8_SOFT = 0x1100;
    int AL_MONO16_SOFT = 0x1101;
    int AL_MONO32F_SOFT = 0x10010;
    int AL_STEREO8_SOFT = 0x1102;
    int AL_STEREO16_SOFT = 0x1103;
    int AL_STEREO32F_SOFT = 0x10011;
    int AL_QUAD8_SOFT = 0x1204;
    int AL_QUAD16_SOFT = 0x1205;
    int AL_QUAD32F_SOFT = 0x1206;
    int AL_REAR8_SOFT = 0x1207;
    int AL_REAR16_SOFT = 0x1208;
    int AL_REAR32F_SOFT = 0x1209;
    int AL_5POINT1_8_SOFT = 0x120A;
    int AL_5POINT1_16_SOFT = 0x120B;
    int AL_5POINT1_32F_SOFT = 0x120C;
    int AL_6POINT1_8_SOFT = 0x120D;
    int AL_6POINT1_16_SOFT = 0x120E;
    int AL_6POINT1_32F_SOFT = 0x120F;
    int AL_7POINT1_8_SOFT = 0x1210;
    int AL_7POINT1_16_SOFT = 0x1211;
    int AL_7POINT1_32F_SOFT = 0x1212;
    int AL_INTERNAL_FORMAT_SOFT = 0x2008;
    int AL_BYTE_LENGTH_SOFT = 0x2009;
    int AL_SAMPLE_LENGTH_SOFT = 0x200A;
    int AL_SEC_LENGTH_SOFT = 0x200B;
    int AL_DIRECT_CHANNELS_SOFT = 0x1033;
    int ALC_FORMAT_CHANNELS_SOFT = 0x1990;
    int ALC_FORMAT_TYPE_SOFT = 0x1991;
    int ALC_BYTE_SOFT = 0x1400;
    int ALC_UNSIGNED_BYTE_SOFT = 0x1401;
    int ALC_SHORT_SOFT = 0x1402;
    int ALC_UNSIGNED_SHORT_SOFT = 0x1403;
    int ALC_INT_SOFT = 0x1404;
    int ALC_UNSIGNED_INT_SOFT = 0x1405;
    int ALC_FLOAT_SOFT = 0x1406;
    int ALC_MONO_SOFT = 0x1500;
    int ALC_STEREO_SOFT = 0x1501;
    int ALC_QUAD_SOFT = 0x1503;
    int ALC_5POINT1_SOFT = 0x1504;
    int ALC_6POINT1_SOFT = 0x1505;
    int ALC_7POINT1_SOFT = 0x1506;
    int AL_STEREO_ANGLES = 0x1030;
    int AL_SOURCE_RADIUS = 0x1031;
    int AL_SAMPLE_OFFSET_LATENCY_SOFT = 0x1200;
    int AL_SEC_OFFSET_LATENCY_SOFT = 0x1201;
    int ALC_DEFAULT_FILTER_ORDER = 0x1100;
    int AL_DEFERRED_UPDATES_SOFT = 0xC002;
    int AL_UNPACK_BLOCK_ALIGNMENT_SOFT = 0x200C;
    int AL_PACK_BLOCK_ALIGNMENT_SOFT = 0x200D;
    int AL_FORMAT_MONO_MSADPCM_SOFT = 0x1302;
    int AL_FORMAT_STEREO_MSADPCM_SOFT = 0x1303;
    int AL_FORMAT_BFORMAT2D_8 = 0x20021;
    int AL_FORMAT_BFORMAT2D_16 = 0x20022;
    int AL_FORMAT_BFORMAT2D_FLOAT32 = 0x20023;
    int AL_FORMAT_BFORMAT3D_8 = 0x20031;
    int AL_FORMAT_BFORMAT3D_16 = 0x20032;
    int AL_FORMAT_BFORMAT3D_FLOAT32 = 0x20033;
    int AL_FORMAT_BFORMAT2D_MULAW = 0x10031;
    int AL_FORMAT_BFORMAT3D_MULAW = 0x10032;
    int ALC_HRTF_SOFT = 0x1992;
    int ALC_DONT_CARE_SOFT = 0x0002;
    int ALC_HRTF_STATUS_SOFT = 0x1993;
    int ALC_HRTF_DISABLED_SOFT = 0x0000;
    int ALC_HRTF_ENABLED_SOFT = 0x0001;
    int ALC_HRTF_DENIED_SOFT = 0x0002;
    int ALC_HRTF_REQUIRED_SOFT = 0x0003;
    int ALC_HRTF_HEADPHONES_DETECTED_SOFT = 0x0004;
    int ALC_HRTF_UNSUPPORTED_FORMAT_SOFT = 0x0005;
    int ALC_NUM_HRTF_SPECIFIERS_SOFT = 0x1994;
    int ALC_HRTF_SPECIFIER_SOFT = 0x1995;
    int ALC_HRTF_ID_SOFT = 0x1996;
    int AL_GAIN_LIMIT_SOFT = 0x200E;
    int AL_NUM_RESAMPLERS_SOFT = 0x1210;
    int AL_DEFAULT_RESAMPLER_SOFT = 0x1211;
    int AL_SOURCE_RESAMPLER_SOFT = 0x1212;
    int AL_RESAMPLER_NAME_SOFT = 0x1213;
    int AL_SOURCE_SPATIALIZE_SOFT = 0x1214;
    int AL_AUTO_SOFT = 0x0002;
    int ALC_OUTPUT_LIMITER_SOFT = 0x199A;
    int ALC_DEVICE_CLOCK_SOFT = 0x1600;
    int ALC_DEVICE_LATENCY_SOFT = 0x1601;
    int ALC_DEVICE_CLOCK_LATENCY_SOFT = 0x1602;
    int AL_SAMPLE_OFFSET_CLOCK_SOFT = 0x1202;
    int AL_SEC_OFFSET_CLOCK_SOFT = 0x1203;
    int AL_DROP_UNMATCHED_SOFT = 0x0001;
    int AL_REMIX_UNMATCHED_SOFT = 0x0002;
    int AL_AMBISONIC_LAYOUT_SOFT = 0x1997;
    int AL_AMBISONIC_SCALING_SOFT = 0x1998;
    int AL_FUMA_SOFT = 0x0000;
    int AL_ACN_SOFT = 0x0001;
    int AL_SN3D_SOFT = 0x0001;
    int AL_N3D_SOFT = 0x0002;
    int ALC_AMBISONIC_LAYOUT_SOFT = 0x1997;
    int ALC_AMBISONIC_SCALING_SOFT = 0x1998;
    int ALC_AMBISONIC_ORDER_SOFT = 0x1999;
    int ALC_MAX_AMBISONIC_ORDER_SOFT = 0x199B;
    int ALC_BFORMAT3D_SOFT = 0x1507;
    int ALC_FUMA_SOFT = 0x0000;
    int ALC_ACN_SOFT = 0x0001;
    int ALC_SN3D_SOFT = 0x0001;
    int ALC_N3D_SOFT = 0x0002;
    int AL_EFFECTSLOT_TARGET_SOFT = 0x199C;
    int AL_EVENT_CALLBACK_FUNCTION_SOFT = 0x19A2;
    int AL_EVENT_CALLBACK_USER_PARAM_SOFT = 0x19A3;
    int AL_EVENT_TYPE_BUFFER_COMPLETED_SOFT = 0x19A4;
    int AL_EVENT_TYPE_SOURCE_STATE_CHANGED_SOFT = 0x19A5;
    int AL_EVENT_TYPE_DISCONNECTED_SOFT = 0x19A6;
    int AL_BUFFER_CALLBACK_FUNCTION_SOFT = 0x19A0;
    int AL_BUFFER_CALLBACK_USER_PARAM_SOFT = 0x19A1;
    int AL_FORMAT_UHJ2CHN8_SOFT = 0x19A2;
    int AL_FORMAT_UHJ2CHN16_SOFT = 0x19A3;
    int AL_FORMAT_UHJ2CHN_FLOAT32_SOFT = 0x19A4;
    int AL_FORMAT_UHJ3CHN8_SOFT = 0x19A5;
    int AL_FORMAT_UHJ3CHN16_SOFT = 0x19A6;
    int AL_FORMAT_UHJ3CHN_FLOAT32_SOFT = 0x19A7;
    int AL_FORMAT_UHJ4CHN8_SOFT = 0x19A8;
    int AL_FORMAT_UHJ4CHN16_SOFT = 0x19A9;
    int AL_FORMAT_UHJ4CHN_FLOAT32_SOFT = 0x19AA;
    int AL_STEREO_MODE_SOFT = 0x19B0;
    int AL_NORMAL_SOFT = 0x0000;
    int AL_SUPER_STEREO_SOFT = 0x0001;
    int AL_SUPER_STEREO_WIDTH_SOFT = 0x19B1;
    int AL_FORMAT_UHJ2CHN_MULAW_SOFT = 0x19B3;
    int AL_FORMAT_UHJ2CHN_ALAW_SOFT = 0x19B4;
    int AL_FORMAT_UHJ2CHN_IMA4_SOFT = 0x19B5;
    int AL_FORMAT_UHJ2CHN_MSADPCM_SOFT = 0x19B6;
    int AL_FORMAT_UHJ3CHN_MULAW_SOFT = 0x19B7;
    int AL_FORMAT_UHJ3CHN_ALAW_SOFT = 0x19B8;
    int AL_FORMAT_UHJ4CHN_MULAW_SOFT = 0x19B9;
    int AL_FORMAT_UHJ4CHN_ALAW_SOFT = 0x19BA;
    int ALC_OUTPUT_MODE_SOFT = 0x19AC;
    int ALC_ANY_SOFT = 0x19AD;
    int ALC_STEREO_BASIC_SOFT = 0x19AE;
    int ALC_STEREO_UHJ_SOFT = 0x19AF;
    int ALC_STEREO_HRTF_SOFT = 0x19B2;
    int ALC_SURROUND_5_1_SOFT = 0x1504;
    int ALC_SURROUND_6_1_SOFT = 0x1505;
    int ALC_SURROUND_7_1_SOFT = 0x1506;
    int ALC_CONTEXT_FLAGS_EXT = 0x19CF;
    int ALC_CONTEXT_DEBUG_BIT_EXT = 0x0001;
    int AL_DONT_CARE_EXT = 0x0002;
    int AL_DEBUG_OUTPUT_EXT = 0x19B2;
    int AL_DEBUG_CALLBACK_FUNCTION_EXT = 0x19B3;
    int AL_DEBUG_CALLBACK_USER_PARAM_EXT = 0x19B4;
    int AL_DEBUG_SOURCE_API_EXT = 0x19B5;
    int AL_DEBUG_SOURCE_AUDIO_SYSTEM_EXT = 0x19B6;
    int AL_DEBUG_SOURCE_THIRD_PARTY_EXT = 0x19B7;
    int AL_DEBUG_SOURCE_APPLICATION_EXT = 0x19B8;
    int AL_DEBUG_SOURCE_OTHER_EXT = 0x19B9;
    int AL_DEBUG_TYPE_ERROR_EXT = 0x19BA;
    int AL_DEBUG_TYPE_DEPRECATED_BEHAVIOR_EXT = 0x19BB;
    int AL_DEBUG_TYPE_UNDEFINED_BEHAVIOR_EXT = 0x19BC;
    int AL_DEBUG_TYPE_PORTABILITY_EXT = 0x19BD;
    int AL_DEBUG_TYPE_PERFORMANCE_EXT = 0x19BE;
    int AL_DEBUG_TYPE_MARKER_EXT = 0x19BF;
    int AL_DEBUG_TYPE_PUSH_GROUP_EXT = 0x19C0;
    int AL_DEBUG_TYPE_POP_GROUP_EXT = 0x19C1;
    int AL_DEBUG_TYPE_OTHER_EXT = 0x19C2;
    int AL_DEBUG_SEVERITY_HIGH_EXT = 0x19C3;
    int AL_DEBUG_SEVERITY_MEDIUM_EXT = 0x19C4;
    int AL_DEBUG_SEVERITY_LOW_EXT = 0x19C5;
    int AL_DEBUG_SEVERITY_NOTIFICATION_EXT = 0x19C6;
    int AL_DEBUG_LOGGED_MESSAGES_EXT = 0x19C7;
    int AL_DEBUG_NEXT_LOGGED_MESSAGE_LENGTH_EXT = 0x19C8;
    int AL_MAX_DEBUG_MESSAGE_LENGTH_EXT = 0x19C9;
    int AL_MAX_DEBUG_LOGGED_MESSAGES_EXT = 0x19CA;
    int AL_MAX_DEBUG_GROUP_STACK_DEPTH_EXT = 0x19CB;
    int AL_MAX_LABEL_LENGTH_EXT = 0x19CC;
    int AL_STACK_OVERFLOW_EXT = 0x19CD;
    int AL_STACK_UNDERFLOW_EXT = 0x19CE;
    int AL_CONTEXT_FLAGS_EXT = 0x19CF;
    int AL_BUFFER_EXT = 0x1009;
    int AL_SOURCE_EXT = 0x19D0;
    int AL_FILTER_EXT = 0x19D1;
    int AL_EFFECT_EXT = 0x19D2;
    int AL_AUXILIARY_EFFECT_SLOT_EXT = 0x19D3;
    int ALC_PLAYBACK_DEVICE_SOFT = 0x19D4;
    int ALC_CAPTURE_DEVICE_SOFT = 0x19D5;
    int ALC_EVENT_TYPE_DEFAULT_DEVICE_CHANGED_SOFT = 0x19D6;
    int ALC_EVENT_TYPE_DEVICE_ADDED_SOFT = 0x19D7;
    int ALC_EVENT_TYPE_DEVICE_REMOVED_SOFT = 0x19D8;
    int ALC_EVENT_SUPPORTED_SOFT = 0x19D9;
    int ALC_EVENT_NOT_SUPPORTED_SOFT = 0x19DA;
    int AL_UNPACK_AMBISONIC_ORDER_SOFT = 0x199D;

    @FFMDefinition("void alBufferDataStatic(const ALuint buffer, ALenum format, ALvoid* data, ALsizei size, ALsizei freq)")
    void BufferDataStatic(int buffer, int format, @FFMNullable MemorySegment data, int size, int freq);

    @FFMDefinition("void alGenEffects(ALsizei n, ALuint* effects)")
    void GenEffects(int n, @FFMNullable MemorySegment effects);

    @FFMDefinition("void alDeleteEffects(ALsizei n, const ALuint* effects)")
    void DeleteEffects(int n, @FFMNullable MemorySegment effects);

    @FFMDefinition("ALboolean alIsEffect(ALuint effect)")
    boolean IsEffect(int effect);

    @FFMDefinition("void alEffecti(ALuint effect, ALenum param, ALint iValue)")
    void Effecti(int effect, int param, int iValue);

    @FFMDefinition("void alEffectiv(ALuint effect, ALenum param, const ALint* piValues)")
    void Effectiv(int effect, int param, @FFMNullable MemorySegment piValues);

    @FFMDefinition("void alEffectf(ALuint effect, ALenum param, ALfloat flValue)")
    void Effectf(int effect, int param, float flValue);

    @FFMDefinition("void alEffectfv(ALuint effect, ALenum param, const ALfloat* pflValues)")
    void Effectfv(int effect, int param, @FFMNullable MemorySegment pflValues);

    @FFMDefinition("void alGetEffecti(ALuint effect, ALenum param, ALint* piValue)")
    void GetEffecti(int effect, int param, @FFMNullable MemorySegment piValue);

    @FFMDefinition("void alGetEffectiv(ALuint effect, ALenum param, ALint* piValues)")
    void GetEffectiv(int effect, int param, @FFMNullable MemorySegment piValues);

    @FFMDefinition("void alGetEffectf(ALuint effect, ALenum param, ALfloat* pflValue)")
    void GetEffectf(int effect, int param, @FFMNullable MemorySegment pflValue);

    @FFMDefinition("void alGetEffectfv(ALuint effect, ALenum param, ALfloat* pflValues)")
    void GetEffectfv(int effect, int param, @FFMNullable MemorySegment pflValues);

    @FFMDefinition("void alGenFilters(ALsizei n, ALuint* filters)")
    void GenFilters(int n, @FFMNullable MemorySegment filters);

    @FFMDefinition("void alDeleteFilters(ALsizei n, const ALuint* filters)")
    void DeleteFilters(int n, @FFMNullable MemorySegment filters);

    @FFMDefinition("ALboolean alIsFilter(ALuint filter)")
    boolean IsFilter(int filter);

    @FFMDefinition("void alFilteri(ALuint filter, ALenum param, ALint iValue)")
    void Filteri(int filter, int param, int iValue);

    @FFMDefinition("void alFilteriv(ALuint filter, ALenum param, const ALint* piValues)")
    void Filteriv(int filter, int param, @FFMNullable MemorySegment piValues);

    @FFMDefinition("void alFilterf(ALuint filter, ALenum param, ALfloat flValue)")
    void Filterf(int filter, int param, float flValue);

    @FFMDefinition("void alFilterfv(ALuint filter, ALenum param, const ALfloat* pflValues)")
    void Filterfv(int filter, int param, @FFMNullable MemorySegment pflValues);

    @FFMDefinition("void alGetFilteri(ALuint filter, ALenum param, ALint* piValue)")
    void GetFilteri(int filter, int param, @FFMNullable MemorySegment piValue);

    @FFMDefinition("void alGetFilteriv(ALuint filter, ALenum param, ALint* piValues)")
    void GetFilteriv(int filter, int param, @FFMNullable MemorySegment piValues);

    @FFMDefinition("void alGetFilterf(ALuint filter, ALenum param, ALfloat* pflValue)")
    void GetFilterf(int filter, int param, @FFMNullable MemorySegment pflValue);

    @FFMDefinition("void alGetFilterfv(ALuint filter, ALenum param, ALfloat* pflValues)")
    void GetFilterfv(int filter, int param, @FFMNullable MemorySegment pflValues);

    @FFMDefinition("void alGenAuxiliaryEffectSlots(ALsizei n, ALuint* effectslots)")
    void GenAuxiliaryEffectSlots(int n, @FFMNullable MemorySegment effectslots);

    @FFMDefinition("void alDeleteAuxiliaryEffectSlots(ALsizei n, const ALuint* effectslots)")
    void DeleteAuxiliaryEffectSlots(int n, @FFMNullable MemorySegment effectslots);

    @FFMDefinition("ALboolean alIsAuxiliaryEffectSlot(ALuint effectslot)")
    boolean IsAuxiliaryEffectSlot(int effectslot);

    @FFMDefinition("void alAuxiliaryEffectSloti(ALuint effectslot, ALenum param, ALint iValue)")
    void AuxiliaryEffectSloti(int effectslot, int param, int iValue);

    @FFMDefinition("void alAuxiliaryEffectSlotiv(ALuint effectslot, ALenum param, const ALint* piValues)")
    void AuxiliaryEffectSlotiv(int effectslot, int param, @FFMNullable MemorySegment piValues);

    @FFMDefinition("void alAuxiliaryEffectSlotf(ALuint effectslot, ALenum param, ALfloat flValue)")
    void AuxiliaryEffectSlotf(int effectslot, int param, float flValue);

    @FFMDefinition("void alAuxiliaryEffectSlotfv(ALuint effectslot, ALenum param, const ALfloat* pflValues)")
    void AuxiliaryEffectSlotfv(int effectslot, int param, @FFMNullable MemorySegment pflValues);

    @FFMDefinition("void alGetAuxiliaryEffectSloti(ALuint effectslot, ALenum param, ALint* piValue)")
    void GetAuxiliaryEffectSloti(int effectslot, int param, @FFMNullable MemorySegment piValue);

    @FFMDefinition("void alGetAuxiliaryEffectSlotiv(ALuint effectslot, ALenum param, ALint* piValues)")
    void GetAuxiliaryEffectSlotiv(int effectslot, int param, @FFMNullable MemorySegment piValues);

    @FFMDefinition("void alGetAuxiliaryEffectSlotf(ALuint effectslot, ALenum param, ALfloat* pflValue)")
    void GetAuxiliaryEffectSlotf(int effectslot, int param, @FFMNullable MemorySegment pflValue);

    @FFMDefinition("void alGetAuxiliaryEffectSlotfv(ALuint effectslot, ALenum param, ALfloat* pflValues)")
    void GetAuxiliaryEffectSlotfv(int effectslot, int param, @FFMNullable MemorySegment pflValues);

    @FFMDefinition("ALCboolean alcSetThreadContext(ALCcontext* context)")
    boolean cSetThreadContext(@FFMNullable MemorySegment context);

    @FFMDefinition("ALCcontext* alcGetThreadContext()")
    MemorySegment cGetThreadContext();

    @FFMDefinition("void alBufferSubDataSOFT(ALuint buffer, ALenum format, const ALvoid* data, ALsizei offset, ALsizei length)")
    void BufferSubDataSOFT(int buffer, int format, @FFMNullable MemorySegment data, int offset, int length);

    @FFMDefinition("void alRequestFoldbackStart(ALenum mode, ALsizei count, ALsizei length, ALfloat* mem, LPALFOLDBACKCALLBACK callback)")
    void RequestFoldbackStart(int mode, int count, int length, @FFMNullable MemorySegment mem, @FFMNullable MemorySegment callback);

    @FFMDefinition("void alRequestFoldbackStart(ALenum mode, ALsizei count, ALsizei length, ALfloat* mem, LPALFOLDBACKCALLBACK callback)")
    void RequestFoldbackStart(@Nullable Arena arena, int mode, int count, int length, @FFMNullable MemorySegment mem, @Nullable ALFoldbackCallback callback);

    @FFMDefinition("void alRequestFoldbackStop()")
    void RequestFoldbackStop();

    @FFMDefinition("void alBufferSamplesSOFT(ALuint buffer, ALuint samplerate, ALenum internalformat, ALsizei samples, ALenum channels, ALenum type, const ALvoid* data)")
    void BufferSamplesSOFT(int buffer, int samplerate, int internalformat, int samples, int channels, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("void alBufferSubSamplesSOFT(ALuint buffer, ALsizei offset, ALsizei samples, ALenum channels, ALenum type, const ALvoid* data)")
    void BufferSubSamplesSOFT(int buffer, int offset, int samples, int channels, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("void alGetBufferSamplesSOFT(ALuint buffer, ALsizei offset, ALsizei samples, ALenum channels, ALenum type, ALvoid* data)")
    void GetBufferSamplesSOFT(int buffer, int offset, int samples, int channels, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("ALboolean alIsBufferFormatSupportedSOFT(ALenum format)")
    boolean IsBufferFormatSupportedSOFT(int format);

    @FFMDefinition("ALCdevice* alcLoopbackOpenDeviceSOFT(const ALCchar* deviceName)")
    MemorySegment cLoopbackOpenDeviceSOFT(@FFMNullable MemorySegment deviceName);

    @FFMDefinition("ALCboolean alcIsRenderFormatSupportedSOFT(ALCdevice* device, ALCsizei freq, ALCenum channels, ALCenum type)")
    boolean cIsRenderFormatSupportedSOFT(@FFMNullable MemorySegment device, int freq, int channels, int type);

    @FFMDefinition("void alcRenderSamplesSOFT(ALCdevice* device, ALCvoid* buffer, ALCsizei samples)")
    void cRenderSamplesSOFT(@FFMNullable MemorySegment device, @FFMNullable MemorySegment buffer, int samples);

    @FFMDefinition("void alSourcedSOFT(ALuint source, ALenum param, ALdouble value)")
    void SourcedSOFT(int source, int param, double value);

    @FFMDefinition("void alSource3dSOFT(ALuint source, ALenum param, ALdouble value1, ALdouble value2, ALdouble value3)")
    void Source3dSOFT(int source, int param, double value1, double value2, double value3);

    @FFMDefinition("void alSourcedvSOFT(ALuint source, ALenum param, const ALdouble* values)")
    void SourcedvSOFT(int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetSourcedSOFT(ALuint source, ALenum param, ALdouble* value)")
    void GetSourcedSOFT(int source, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetSource3dSOFT(ALuint source, ALenum param, ALdouble* value1, ALdouble* value2, ALdouble* value3)")
    void GetSource3dSOFT(int source, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetSourcedvSOFT(ALuint source, ALenum param, ALdouble* values)")
    void GetSourcedvSOFT(int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alSourcei64SOFT(ALuint source, ALenum param, ALint64SOFT value)")
    void Sourcei64SOFT(int source, int param, long value);

    @FFMDefinition("void alSource3i64SOFT(ALuint source, ALenum param, ALint64SOFT value1, ALint64SOFT value2, ALint64SOFT value3)")
    void Source3i64SOFT(int source, int param, long value1, long value2, long value3);

    @FFMDefinition("void alSourcei64vSOFT(ALuint source, ALenum param, const ALint64SOFT* values)")
    void Sourcei64vSOFT(int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetSourcei64SOFT(ALuint source, ALenum param, ALint64SOFT* value)")
    void GetSourcei64SOFT(int source, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetSource3i64SOFT(ALuint source, ALenum param, ALint64SOFT* value1, ALint64SOFT* value2, ALint64SOFT* value3)")
    void GetSource3i64SOFT(int source, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetSourcei64vSOFT(ALuint source, ALenum param, ALint64SOFT* values)")
    void GetSourcei64vSOFT(int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alDeferUpdatesSOFT()")
    void DeferUpdatesSOFT();

    @FFMDefinition("void alProcessUpdatesSOFT()")
    void ProcessUpdatesSOFT();

    @FFMDefinition("void alcDevicePauseSOFT(ALCdevice* device)")
    void cDevicePauseSOFT(@FFMNullable MemorySegment device);

    @FFMDefinition("void alcDeviceResumeSOFT(ALCdevice* device)")
    void cDeviceResumeSOFT(@FFMNullable MemorySegment device);

    @FFMDefinition("const ALCchar* alcGetStringiSOFT(ALCdevice* device, ALCenum paramName, ALCsizei index)")
    MemorySegment cGetStringiSOFT(@FFMNullable MemorySegment device, int paramName, int index);

    @FFMDefinition("ALCboolean alcResetDeviceSOFT(ALCdevice* device, const ALCint* attribs)")
    boolean cResetDeviceSOFT(@FFMNullable MemorySegment device, @FFMNullable MemorySegment attribs);

    @FFMDefinition("const ALchar* alGetStringiSOFT(ALenum pname, ALsizei index)")
    MemorySegment GetStringiSOFT(int pname, int index);

    @FFMDefinition("void alcGetInteger64vSOFT(ALCdevice* device, ALCenum pname, ALsizei size, ALCint64SOFT* values)")
    void cGetInteger64vSOFT(@FFMNullable MemorySegment device, int pname, int size, @FFMNullable MemorySegment values);

    @FFMDefinition("void alEventControlSOFT(ALsizei count, const ALenum* types, ALboolean enable)")
    void EventControlSOFT(int count, @FFMNullable MemorySegment types, boolean enable);

    @FFMDefinition("void alEventCallbackSOFT(ALEVENTPROCSOFT callback, void* userParam)")
    void EventCallbackSOFT(@FFMNullable MemorySegment callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("void alEventCallbackSOFT(ALEVENTPROCSOFT callback, void* userParam)")
    void EventCallbackSOFT(@Nullable Arena arena, @Nullable ALEventProcSOFT callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("void* alGetPointerSOFT(ALenum pname)")
    MemorySegment GetPointerSOFT(int pname);

    @FFMDefinition("void alGetPointervSOFT(ALenum pname, void** values)")
    void GetPointervSOFT(int pname, @FFMNullable MemorySegment values);

    @FFMDefinition("ALCboolean alcReopenDeviceSOFT(ALCdevice* device, const ALCchar* deviceName, const ALCint* attribs)")
    boolean cReopenDeviceSOFT(@FFMNullable MemorySegment device, @FFMNullable MemorySegment deviceName, @FFMNullable MemorySegment attribs);

    @FFMDefinition("void alBufferCallbackSOFT(ALuint buffer, ALenum format, ALsizei freq, ALBUFFERCALLBACKTYPESOFT callback, ALvoid* userptr)")
    void BufferCallbackSOFT(int buffer, int format, int freq, @FFMNullable MemorySegment callback, @FFMNullable MemorySegment userptr);

    @FFMDefinition("void alBufferCallbackSOFT(ALuint buffer, ALenum format, ALsizei freq, ALBUFFERCALLBACKTYPESOFT callback, ALvoid* userptr)")
    void BufferCallbackSOFT(@Nullable Arena arena, int buffer, int format, int freq, @Nullable ALBufferCallbackTypeSOFT callback, @FFMNullable MemorySegment userptr);

    @FFMDefinition("void alGetBufferPtrSOFT(ALuint buffer, ALenum param, ALvoid** ptr)")
    void GetBufferPtrSOFT(int buffer, int param, @FFMNullable MemorySegment ptr);

    @FFMDefinition("void alGetBuffer3PtrSOFT(ALuint buffer, ALenum param, ALvoid** ptr0, ALvoid** ptr1, ALvoid** ptr2)")
    void GetBuffer3PtrSOFT(int buffer, int param, @FFMNullable MemorySegment ptr0, @FFMNullable MemorySegment ptr1, @FFMNullable MemorySegment ptr2);

    @FFMDefinition("void alGetBufferPtrvSOFT(ALuint buffer, ALenum param, ALvoid** ptr)")
    void GetBufferPtrvSOFT(int buffer, int param, @FFMNullable MemorySegment ptr);

    @FFMDefinition("void alSourcePlayAtTimeSOFT(ALuint source, ALint64SOFT start_time)")
    void SourcePlayAtTimeSOFT(int source, long start_time);

    @FFMDefinition("void alSourcePlayAtTimevSOFT(ALsizei n, const ALuint* sources, ALint64SOFT start_time)")
    void SourcePlayAtTimevSOFT(int n, @FFMNullable MemorySegment sources, long start_time);

    @FFMDefinition("void alDebugMessageCallbackEXT(ALDEBUGPROCEXT callback, void* userParam)")
    void DebugMessageCallbackEXT(@FFMNullable MemorySegment callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("void alDebugMessageCallbackEXT(ALDEBUGPROCEXT callback, void* userParam)")
    void DebugMessageCallbackEXT(@Nullable Arena arena, @Nullable ALDebugProcEXT callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("void alDebugMessageInsertEXT(ALenum source, ALenum type, ALuint id, ALenum severity, ALsizei length, const ALchar* message)")
    void DebugMessageInsertEXT(int source, int type, int id, int severity, int length, @FFMNullable MemorySegment message);

    @FFMDefinition("void alDebugMessageControlEXT(ALenum source, ALenum type, ALenum severity, ALsizei count, const ALuint* ids, ALboolean enable)")
    void DebugMessageControlEXT(int source, int type, int severity, int count, @FFMNullable MemorySegment ids, boolean enable);

    @FFMDefinition("void alPushDebugGroupEXT(ALenum source, ALuint id, ALsizei length, const ALchar* message)")
    void PushDebugGroupEXT(int source, int id, int length, @FFMNullable MemorySegment message);

    @FFMDefinition("void alPopDebugGroupEXT()")
    void PopDebugGroupEXT();

    @FFMDefinition("ALuint alGetDebugMessageLogEXT(ALuint count, ALsizei logBufSize, ALenum* sources, ALenum* types, ALuint* ids, ALenum* severities, ALsizei* lengths, ALchar* logBuf)")
    int GetDebugMessageLogEXT(int count, int logBufSize, @FFMNullable MemorySegment sources, @FFMNullable MemorySegment types, @FFMNullable MemorySegment ids, @FFMNullable MemorySegment severities, @FFMNullable MemorySegment lengths, @FFMNullable MemorySegment logBuf);

    @FFMDefinition("void alObjectLabelEXT(ALenum identifier, ALuint name, ALsizei length, const ALchar* label)")
    void ObjectLabelEXT(int identifier, int name, int length, @FFMNullable MemorySegment label);

    @FFMDefinition("void alGetObjectLabelEXT(ALenum identifier, ALuint name, ALsizei bufSize, ALsizei* length, ALchar* label)")
    void GetObjectLabelEXT(int identifier, int name, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment label);

    @FFMDefinition("void* alGetPointerEXT(ALenum pname)")
    MemorySegment GetPointerEXT(int pname);

    @FFMDefinition("void alGetPointervEXT(ALenum pname, void** values)")
    void GetPointervEXT(int pname, @FFMNullable MemorySegment values);

    @FFMDefinition("ALCenum alcEventIsSupportedSOFT(ALCenum eventType, ALCenum deviceType)")
    int cEventIsSupportedSOFT(int eventType, int deviceType);

    @FFMDefinition("ALCboolean alcEventControlSOFT(ALCsizei count, const ALCenum* events, ALCboolean enable)")
    boolean cEventControlSOFT(int count, @FFMNullable MemorySegment events, boolean enable);

    @FFMDefinition("void alcEventCallbackSOFT(ALCEVENTPROCTYPESOFT callback, void* userParam)")
    void cEventCallbackSOFT(@FFMNullable MemorySegment callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("void alcEventCallbackSOFT(ALCEVENTPROCTYPESOFT callback, void* userParam)")
    void cEventCallbackSOFT(@Nullable Arena arena, @Nullable ALCEventProcTypeSOFT callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("ALCvoid* alcGetProcAddress2(ALCdevice* device, const ALCchar* funcName)")
    MemorySegment cGetProcAddress2(@FFMNullable MemorySegment device, @FFMNullable MemorySegment funcName);

    @FFMDefinition("void alEnableDirect(ALCcontext* context, ALenum capability)")
    void EnableDirect(@FFMNullable MemorySegment context, int capability);

    @FFMDefinition("void alDisableDirect(ALCcontext* context, ALenum capability)")
    void DisableDirect(@FFMNullable MemorySegment context, int capability);

    @FFMDefinition("ALboolean alIsEnabledDirect(ALCcontext* context, ALenum capability)")
    boolean IsEnabledDirect(@FFMNullable MemorySegment context, int capability);

    @FFMDefinition("void alDopplerFactorDirect(ALCcontext* context, ALfloat value)")
    void DopplerFactorDirect(@FFMNullable MemorySegment context, float value);

    @FFMDefinition("void alSpeedOfSoundDirect(ALCcontext* context, ALfloat value)")
    void SpeedOfSoundDirect(@FFMNullable MemorySegment context, float value);

    @FFMDefinition("void alDistanceModelDirect(ALCcontext* context, ALenum distanceModel)")
    void DistanceModelDirect(@FFMNullable MemorySegment context, int distanceModel);

    @FFMDefinition("const ALchar* alGetStringDirect(ALCcontext* context, ALenum param)")
    MemorySegment GetStringDirect(@FFMNullable MemorySegment context, int param);

    @FFMDefinition("void alGetBooleanvDirect(ALCcontext* context, ALenum param, ALboolean* values)")
    void GetBooleanvDirect(@FFMNullable MemorySegment context, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetIntegervDirect(ALCcontext* context, ALenum param, ALint* values)")
    void GetIntegervDirect(@FFMNullable MemorySegment context, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetFloatvDirect(ALCcontext* context, ALenum param, ALfloat* values)")
    void GetFloatvDirect(@FFMNullable MemorySegment context, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetDoublevDirect(ALCcontext* context, ALenum param, ALdouble* values)")
    void GetDoublevDirect(@FFMNullable MemorySegment context, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("ALboolean alGetBooleanDirect(ALCcontext* context, ALenum param)")
    boolean GetBooleanDirect(@FFMNullable MemorySegment context, int param);

    @FFMDefinition("ALint alGetIntegerDirect(ALCcontext* context, ALenum param)")
    int GetIntegerDirect(@FFMNullable MemorySegment context, int param);

    @FFMDefinition("ALfloat alGetFloatDirect(ALCcontext* context, ALenum param)")
    float GetFloatDirect(@FFMNullable MemorySegment context, int param);

    @FFMDefinition("ALdouble alGetDoubleDirect(ALCcontext* context, ALenum param)")
    double GetDoubleDirect(@FFMNullable MemorySegment context, int param);

    @FFMDefinition("ALenum alGetErrorDirect(ALCcontext* context)")
    int GetErrorDirect(@FFMNullable MemorySegment context);

    @FFMDefinition("ALboolean alIsExtensionPresentDirect(ALCcontext* context, const ALchar* extname)")
    boolean IsExtensionPresentDirect(@FFMNullable MemorySegment context, @FFMNullable MemorySegment extname);

    @FFMDefinition("void* alGetProcAddressDirect(ALCcontext* context, const ALchar* fname)")
    MemorySegment GetProcAddressDirect(@FFMNullable MemorySegment context, @FFMNullable MemorySegment fname);

    @FFMDefinition("ALenum alGetEnumValueDirect(ALCcontext* context, const ALchar* ename)")
    int GetEnumValueDirect(@FFMNullable MemorySegment context, @FFMNullable MemorySegment ename);

    @FFMDefinition("void alListenerfDirect(ALCcontext* context, ALenum param, ALfloat value)")
    void ListenerfDirect(@FFMNullable MemorySegment context, int param, float value);

    @FFMDefinition("void alListener3fDirect(ALCcontext* context, ALenum param, ALfloat value1, ALfloat value2, ALfloat value3)")
    void Listener3fDirect(@FFMNullable MemorySegment context, int param, float value1, float value2, float value3);

    @FFMDefinition("void alListenerfvDirect(ALCcontext* context, ALenum param, const ALfloat* values)")
    void ListenerfvDirect(@FFMNullable MemorySegment context, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alListeneriDirect(ALCcontext* context, ALenum param, ALint value)")
    void ListeneriDirect(@FFMNullable MemorySegment context, int param, int value);

    @FFMDefinition("void alListener3iDirect(ALCcontext* context, ALenum param, ALint value1, ALint value2, ALint value3)")
    void Listener3iDirect(@FFMNullable MemorySegment context, int param, int value1, int value2, int value3);

    @FFMDefinition("void alListenerivDirect(ALCcontext* context, ALenum param, const ALint* values)")
    void ListenerivDirect(@FFMNullable MemorySegment context, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetListenerfDirect(ALCcontext* context, ALenum param, ALfloat* value)")
    void GetListenerfDirect(@FFMNullable MemorySegment context, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetListener3fDirect(ALCcontext* context, ALenum param, ALfloat* value1, ALfloat* value2, ALfloat* value3)")
    void GetListener3fDirect(@FFMNullable MemorySegment context, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetListenerfvDirect(ALCcontext* context, ALenum param, ALfloat* values)")
    void GetListenerfvDirect(@FFMNullable MemorySegment context, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetListeneriDirect(ALCcontext* context, ALenum param, ALint* value)")
    void GetListeneriDirect(@FFMNullable MemorySegment context, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetListener3iDirect(ALCcontext* context, ALenum param, ALint* value1, ALint* value2, ALint* value3)")
    void GetListener3iDirect(@FFMNullable MemorySegment context, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetListenerivDirect(ALCcontext* context, ALenum param, ALint* values)")
    void GetListenerivDirect(@FFMNullable MemorySegment context, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGenSourcesDirect(ALCcontext* context, ALsizei n, ALuint* sources)")
    void GenSourcesDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment sources);

    @FFMDefinition("void alDeleteSourcesDirect(ALCcontext* context, ALsizei n, const ALuint* sources)")
    void DeleteSourcesDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment sources);

    @FFMDefinition("ALboolean alIsSourceDirect(ALCcontext* context, ALuint source)")
    boolean IsSourceDirect(@FFMNullable MemorySegment context, int source);

    @FFMDefinition("void alSourcefDirect(ALCcontext* context, ALuint source, ALenum param, ALfloat value)")
    void SourcefDirect(@FFMNullable MemorySegment context, int source, int param, float value);

    @FFMDefinition("void alSource3fDirect(ALCcontext* context, ALuint source, ALenum param, ALfloat value1, ALfloat value2, ALfloat value3)")
    void Source3fDirect(@FFMNullable MemorySegment context, int source, int param, float value1, float value2, float value3);

    @FFMDefinition("void alSourcefvDirect(ALCcontext* context, ALuint source, ALenum param, const ALfloat* values)")
    void SourcefvDirect(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alSourceiDirect(ALCcontext* context, ALuint source, ALenum param, ALint value)")
    void SourceiDirect(@FFMNullable MemorySegment context, int source, int param, int value);

    @FFMDefinition("void alSource3iDirect(ALCcontext* context, ALuint source, ALenum param, ALint value1, ALint value2, ALint value3)")
    void Source3iDirect(@FFMNullable MemorySegment context, int source, int param, int value1, int value2, int value3);

    @FFMDefinition("void alSourceivDirect(ALCcontext* context, ALuint source, ALenum param, const ALint* values)")
    void SourceivDirect(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetSourcefDirect(ALCcontext* context, ALuint source, ALenum param, ALfloat* value)")
    void GetSourcefDirect(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetSource3fDirect(ALCcontext* context, ALuint source, ALenum param, ALfloat* value1, ALfloat* value2, ALfloat* value3)")
    void GetSource3fDirect(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetSourcefvDirect(ALCcontext* context, ALuint source, ALenum param, ALfloat* values)")
    void GetSourcefvDirect(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetSourceiDirect(ALCcontext* context, ALuint source, ALenum param, ALint* value)")
    void GetSourceiDirect(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetSource3iDirect(ALCcontext* context, ALuint source, ALenum param, ALint* value1, ALint* value2, ALint* value3)")
    void GetSource3iDirect(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetSourceivDirect(ALCcontext* context, ALuint source, ALenum param, ALint* values)")
    void GetSourceivDirect(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alSourcePlayDirect(ALCcontext* context, ALuint source)")
    void SourcePlayDirect(@FFMNullable MemorySegment context, int source);

    @FFMDefinition("void alSourceStopDirect(ALCcontext* context, ALuint source)")
    void SourceStopDirect(@FFMNullable MemorySegment context, int source);

    @FFMDefinition("void alSourceRewindDirect(ALCcontext* context, ALuint source)")
    void SourceRewindDirect(@FFMNullable MemorySegment context, int source);

    @FFMDefinition("void alSourcePauseDirect(ALCcontext* context, ALuint source)")
    void SourcePauseDirect(@FFMNullable MemorySegment context, int source);

    @FFMDefinition("void alSourcePlayvDirect(ALCcontext* context, ALsizei n, const ALuint* sources)")
    void SourcePlayvDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment sources);

    @FFMDefinition("void alSourceStopvDirect(ALCcontext* context, ALsizei n, const ALuint* sources)")
    void SourceStopvDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment sources);

    @FFMDefinition("void alSourceRewindvDirect(ALCcontext* context, ALsizei n, const ALuint* sources)")
    void SourceRewindvDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment sources);

    @FFMDefinition("void alSourcePausevDirect(ALCcontext* context, ALsizei n, const ALuint* sources)")
    void SourcePausevDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment sources);

    @FFMDefinition("void alSourceQueueBuffersDirect(ALCcontext* context, ALuint source, ALsizei nb, const ALuint* buffers)")
    void SourceQueueBuffersDirect(@FFMNullable MemorySegment context, int source, int nb, @FFMNullable MemorySegment buffers);

    @FFMDefinition("void alSourceUnqueueBuffersDirect(ALCcontext* context, ALuint source, ALsizei nb, ALuint* buffers)")
    void SourceUnqueueBuffersDirect(@FFMNullable MemorySegment context, int source, int nb, @FFMNullable MemorySegment buffers);

    @FFMDefinition("void alGenBuffersDirect(ALCcontext* context, ALsizei n, ALuint* buffers)")
    void GenBuffersDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment buffers);

    @FFMDefinition("void alDeleteBuffersDirect(ALCcontext* context, ALsizei n, const ALuint* buffers)")
    void DeleteBuffersDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment buffers);

    @FFMDefinition("ALboolean alIsBufferDirect(ALCcontext* context, ALuint buffer)")
    boolean IsBufferDirect(@FFMNullable MemorySegment context, int buffer);

    @FFMDefinition("void alBufferDataDirect(ALCcontext* context, ALuint buffer, ALenum format, const ALvoid* data, ALsizei size, ALsizei samplerate)")
    void BufferDataDirect(@FFMNullable MemorySegment context, int buffer, int format, @FFMNullable MemorySegment data, int size, int samplerate);

    @FFMDefinition("void alBufferfDirect(ALCcontext* context, ALuint buffer, ALenum param, ALfloat value)")
    void BufferfDirect(@FFMNullable MemorySegment context, int buffer, int param, float value);

    @FFMDefinition("void alBuffer3fDirect(ALCcontext* context, ALuint buffer, ALenum param, ALfloat value1, ALfloat value2, ALfloat value3)")
    void Buffer3fDirect(@FFMNullable MemorySegment context, int buffer, int param, float value1, float value2, float value3);

    @FFMDefinition("void alBufferfvDirect(ALCcontext* context, ALuint buffer, ALenum param, const ALfloat* values)")
    void BufferfvDirect(@FFMNullable MemorySegment context, int buffer, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alBufferiDirect(ALCcontext* context, ALuint buffer, ALenum param, ALint value)")
    void BufferiDirect(@FFMNullable MemorySegment context, int buffer, int param, int value);

    @FFMDefinition("void alBuffer3iDirect(ALCcontext* context, ALuint buffer, ALenum param, ALint value1, ALint value2, ALint value3)")
    void Buffer3iDirect(@FFMNullable MemorySegment context, int buffer, int param, int value1, int value2, int value3);

    @FFMDefinition("void alBufferivDirect(ALCcontext* context, ALuint buffer, ALenum param, const ALint* values)")
    void BufferivDirect(@FFMNullable MemorySegment context, int buffer, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetBufferfDirect(ALCcontext* context, ALuint buffer, ALenum param, ALfloat* value)")
    void GetBufferfDirect(@FFMNullable MemorySegment context, int buffer, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetBuffer3fDirect(ALCcontext* context, ALuint buffer, ALenum param, ALfloat* value1, ALfloat* value2, ALfloat* value3)")
    void GetBuffer3fDirect(@FFMNullable MemorySegment context, int buffer, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetBufferfvDirect(ALCcontext* context, ALuint buffer, ALenum param, ALfloat* values)")
    void GetBufferfvDirect(@FFMNullable MemorySegment context, int buffer, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetBufferiDirect(ALCcontext* context, ALuint buffer, ALenum param, ALint* value)")
    void GetBufferiDirect(@FFMNullable MemorySegment context, int buffer, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetBuffer3iDirect(ALCcontext* context, ALuint buffer, ALenum param, ALint* value1, ALint* value2, ALint* value3)")
    void GetBuffer3iDirect(@FFMNullable MemorySegment context, int buffer, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetBufferivDirect(ALCcontext* context, ALuint buffer, ALenum param, ALint* values)")
    void GetBufferivDirect(@FFMNullable MemorySegment context, int buffer, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGenEffectsDirect(ALCcontext* context, ALsizei n, ALuint* effects)")
    void GenEffectsDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment effects);

    @FFMDefinition("void alDeleteEffectsDirect(ALCcontext* context, ALsizei n, const ALuint* effects)")
    void DeleteEffectsDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment effects);

    @FFMDefinition("ALboolean alIsEffectDirect(ALCcontext* context, ALuint effect)")
    boolean IsEffectDirect(@FFMNullable MemorySegment context, int effect);

    @FFMDefinition("void alEffectiDirect(ALCcontext* context, ALuint effect, ALenum param, ALint iValue)")
    void EffectiDirect(@FFMNullable MemorySegment context, int effect, int param, int iValue);

    @FFMDefinition("void alEffectivDirect(ALCcontext* context, ALuint effect, ALenum param, const ALint* piValues)")
    void EffectivDirect(@FFMNullable MemorySegment context, int effect, int param, @FFMNullable MemorySegment piValues);

    @FFMDefinition("void alEffectfDirect(ALCcontext* context, ALuint effect, ALenum param, ALfloat flValue)")
    void EffectfDirect(@FFMNullable MemorySegment context, int effect, int param, float flValue);

    @FFMDefinition("void alEffectfvDirect(ALCcontext* context, ALuint effect, ALenum param, const ALfloat* pflValues)")
    void EffectfvDirect(@FFMNullable MemorySegment context, int effect, int param, @FFMNullable MemorySegment pflValues);

    @FFMDefinition("void alGetEffectiDirect(ALCcontext* context, ALuint effect, ALenum param, ALint* piValue)")
    void GetEffectiDirect(@FFMNullable MemorySegment context, int effect, int param, @FFMNullable MemorySegment piValue);

    @FFMDefinition("void alGetEffectivDirect(ALCcontext* context, ALuint effect, ALenum param, ALint* piValues)")
    void GetEffectivDirect(@FFMNullable MemorySegment context, int effect, int param, @FFMNullable MemorySegment piValues);

    @FFMDefinition("void alGetEffectfDirect(ALCcontext* context, ALuint effect, ALenum param, ALfloat* pflValue)")
    void GetEffectfDirect(@FFMNullable MemorySegment context, int effect, int param, @FFMNullable MemorySegment pflValue);

    @FFMDefinition("void alGetEffectfvDirect(ALCcontext* context, ALuint effect, ALenum param, ALfloat* pflValues)")
    void GetEffectfvDirect(@FFMNullable MemorySegment context, int effect, int param, @FFMNullable MemorySegment pflValues);

    @FFMDefinition("void alGenFiltersDirect(ALCcontext* context, ALsizei n, ALuint* filters)")
    void GenFiltersDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment filters);

    @FFMDefinition("void alDeleteFiltersDirect(ALCcontext* context, ALsizei n, const ALuint* filters)")
    void DeleteFiltersDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment filters);

    @FFMDefinition("ALboolean alIsFilterDirect(ALCcontext* context, ALuint filter)")
    boolean IsFilterDirect(@FFMNullable MemorySegment context, int filter);

    @FFMDefinition("void alFilteriDirect(ALCcontext* context, ALuint filter, ALenum param, ALint iValue)")
    void FilteriDirect(@FFMNullable MemorySegment context, int filter, int param, int iValue);

    @FFMDefinition("void alFilterivDirect(ALCcontext* context, ALuint filter, ALenum param, const ALint* piValues)")
    void FilterivDirect(@FFMNullable MemorySegment context, int filter, int param, @FFMNullable MemorySegment piValues);

    @FFMDefinition("void alFilterfDirect(ALCcontext* context, ALuint filter, ALenum param, ALfloat flValue)")
    void FilterfDirect(@FFMNullable MemorySegment context, int filter, int param, float flValue);

    @FFMDefinition("void alFilterfvDirect(ALCcontext* context, ALuint filter, ALenum param, const ALfloat* pflValues)")
    void FilterfvDirect(@FFMNullable MemorySegment context, int filter, int param, @FFMNullable MemorySegment pflValues);

    @FFMDefinition("void alGetFilteriDirect(ALCcontext* context, ALuint filter, ALenum param, ALint* piValue)")
    void GetFilteriDirect(@FFMNullable MemorySegment context, int filter, int param, @FFMNullable MemorySegment piValue);

    @FFMDefinition("void alGetFilterivDirect(ALCcontext* context, ALuint filter, ALenum param, ALint* piValues)")
    void GetFilterivDirect(@FFMNullable MemorySegment context, int filter, int param, @FFMNullable MemorySegment piValues);

    @FFMDefinition("void alGetFilterfDirect(ALCcontext* context, ALuint filter, ALenum param, ALfloat* pflValue)")
    void GetFilterfDirect(@FFMNullable MemorySegment context, int filter, int param, @FFMNullable MemorySegment pflValue);

    @FFMDefinition("void alGetFilterfvDirect(ALCcontext* context, ALuint filter, ALenum param, ALfloat* pflValues)")
    void GetFilterfvDirect(@FFMNullable MemorySegment context, int filter, int param, @FFMNullable MemorySegment pflValues);

    @FFMDefinition("void alGenAuxiliaryEffectSlotsDirect(ALCcontext* context, ALsizei n, ALuint* effectslots)")
    void GenAuxiliaryEffectSlotsDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment effectslots);

    @FFMDefinition("void alDeleteAuxiliaryEffectSlotsDirect(ALCcontext* context, ALsizei n, const ALuint* effectslots)")
    void DeleteAuxiliaryEffectSlotsDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment effectslots);

    @FFMDefinition("ALboolean alIsAuxiliaryEffectSlotDirect(ALCcontext* context, ALuint effectslot)")
    boolean IsAuxiliaryEffectSlotDirect(@FFMNullable MemorySegment context, int effectslot);

    @FFMDefinition("void alAuxiliaryEffectSlotiDirect(ALCcontext* context, ALuint effectslot, ALenum param, ALint iValue)")
    void AuxiliaryEffectSlotiDirect(@FFMNullable MemorySegment context, int effectslot, int param, int iValue);

    @FFMDefinition("void alAuxiliaryEffectSlotivDirect(ALCcontext* context, ALuint effectslot, ALenum param, const ALint* piValues)")
    void AuxiliaryEffectSlotivDirect(@FFMNullable MemorySegment context, int effectslot, int param, @FFMNullable MemorySegment piValues);

    @FFMDefinition("void alAuxiliaryEffectSlotfDirect(ALCcontext* context, ALuint effectslot, ALenum param, ALfloat flValue)")
    void AuxiliaryEffectSlotfDirect(@FFMNullable MemorySegment context, int effectslot, int param, float flValue);

    @FFMDefinition("void alAuxiliaryEffectSlotfvDirect(ALCcontext* context, ALuint effectslot, ALenum param, const ALfloat* pflValues)")
    void AuxiliaryEffectSlotfvDirect(@FFMNullable MemorySegment context, int effectslot, int param, @FFMNullable MemorySegment pflValues);

    @FFMDefinition("void alGetAuxiliaryEffectSlotiDirect(ALCcontext* context, ALuint effectslot, ALenum param, ALint* piValue)")
    void GetAuxiliaryEffectSlotiDirect(@FFMNullable MemorySegment context, int effectslot, int param, @FFMNullable MemorySegment piValue);

    @FFMDefinition("void alGetAuxiliaryEffectSlotivDirect(ALCcontext* context, ALuint effectslot, ALenum param, ALint* piValues)")
    void GetAuxiliaryEffectSlotivDirect(@FFMNullable MemorySegment context, int effectslot, int param, @FFMNullable MemorySegment piValues);

    @FFMDefinition("void alGetAuxiliaryEffectSlotfDirect(ALCcontext* context, ALuint effectslot, ALenum param, ALfloat* pflValue)")
    void GetAuxiliaryEffectSlotfDirect(@FFMNullable MemorySegment context, int effectslot, int param, @FFMNullable MemorySegment pflValue);

    @FFMDefinition("void alGetAuxiliaryEffectSlotfvDirect(ALCcontext* context, ALuint effectslot, ALenum param, ALfloat* pflValues)")
    void GetAuxiliaryEffectSlotfvDirect(@FFMNullable MemorySegment context, int effectslot, int param, @FFMNullable MemorySegment pflValues);

    @FFMDefinition("void alBufferDataStaticDirect(ALCcontext* context, ALuint buffer, ALenum format, ALvoid* data, ALsizei size, ALsizei freq)")
    void BufferDataStaticDirect(@FFMNullable MemorySegment context, int buffer, int format, @FFMNullable MemorySegment data, int size, int freq);

    @FFMDefinition("void alDebugMessageCallbackDirectEXT(ALCcontext* context, ALDEBUGPROCEXT callback, void* userParam)")
    void DebugMessageCallbackDirectEXT(@FFMNullable MemorySegment context, @FFMNullable MemorySegment callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("void alDebugMessageCallbackDirectEXT(ALCcontext* context, ALDEBUGPROCEXT callback, void* userParam)")
    void DebugMessageCallbackDirectEXT(@Nullable Arena arena, @FFMNullable MemorySegment context, @Nullable ALDebugProcEXT callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("void alDebugMessageInsertDirectEXT(ALCcontext* context, ALenum source, ALenum type, ALuint id, ALenum severity, ALsizei length, const ALchar* message)")
    void DebugMessageInsertDirectEXT(@FFMNullable MemorySegment context, int source, int type, int id, int severity, int length, @FFMNullable MemorySegment message);

    @FFMDefinition("void alDebugMessageControlDirectEXT(ALCcontext* context, ALenum source, ALenum type, ALenum severity, ALsizei count, const ALuint* ids, ALboolean enable)")
    void DebugMessageControlDirectEXT(@FFMNullable MemorySegment context, int source, int type, int severity, int count, @FFMNullable MemorySegment ids, boolean enable);

    @FFMDefinition("void alPushDebugGroupDirectEXT(ALCcontext* context, ALenum source, ALuint id, ALsizei length, const ALchar* message)")
    void PushDebugGroupDirectEXT(@FFMNullable MemorySegment context, int source, int id, int length, @FFMNullable MemorySegment message);

    @FFMDefinition("void alPopDebugGroupDirectEXT(ALCcontext* context)")
    void PopDebugGroupDirectEXT(@FFMNullable MemorySegment context);

    @FFMDefinition("ALuint alGetDebugMessageLogDirectEXT(ALCcontext* context, ALuint count, ALsizei logBufSize, ALenum* sources, ALenum* types, ALuint* ids, ALenum* severities, ALsizei* lengths, ALchar* logBuf)")
    int GetDebugMessageLogDirectEXT(@FFMNullable MemorySegment context, int count, int logBufSize, @FFMNullable MemorySegment sources, @FFMNullable MemorySegment types, @FFMNullable MemorySegment ids, @FFMNullable MemorySegment severities, @FFMNullable MemorySegment lengths, @FFMNullable MemorySegment logBuf);

    @FFMDefinition("void alObjectLabelDirectEXT(ALCcontext* context, ALenum identifier, ALuint name, ALsizei length, const ALchar* label)")
    void ObjectLabelDirectEXT(@FFMNullable MemorySegment context, int identifier, int name, int length, @FFMNullable MemorySegment label);

    @FFMDefinition("void alGetObjectLabelDirectEXT(ALCcontext* context, ALenum identifier, ALuint name, ALsizei bufSize, ALsizei* length, ALchar* label)")
    void GetObjectLabelDirectEXT(@FFMNullable MemorySegment context, int identifier, int name, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment label);

    @FFMDefinition("void* alGetPointerDirectEXT(ALCcontext* context, ALenum pname)")
    MemorySegment GetPointerDirectEXT(@FFMNullable MemorySegment context, int pname);

    @FFMDefinition("void alGetPointervDirectEXT(ALCcontext* context, ALenum pname, void** values)")
    void GetPointervDirectEXT(@FFMNullable MemorySegment context, int pname, @FFMNullable MemorySegment values);

    @FFMDefinition("void alRequestFoldbackStartDirect(ALCcontext* context, ALenum mode, ALsizei count, ALsizei length, ALfloat* mem, LPALFOLDBACKCALLBACK callback)")
    void RequestFoldbackStartDirect(@FFMNullable MemorySegment context, int mode, int count, int length, @FFMNullable MemorySegment mem, @FFMNullable MemorySegment callback);

    @FFMDefinition("void alRequestFoldbackStartDirect(ALCcontext* context, ALenum mode, ALsizei count, ALsizei length, ALfloat* mem, LPALFOLDBACKCALLBACK callback)")
    void RequestFoldbackStartDirect(@Nullable Arena arena, @FFMNullable MemorySegment context, int mode, int count, int length, @FFMNullable MemorySegment mem, @Nullable ALFoldbackCallback callback);

    @FFMDefinition("void alRequestFoldbackStopDirect(ALCcontext* context)")
    void RequestFoldbackStopDirect(@FFMNullable MemorySegment context);

    @FFMDefinition("void alBufferSubDataDirectSOFT(ALCcontext* context, ALuint buffer, ALenum format, const ALvoid* data, ALsizei offset, ALsizei length)")
    void BufferSubDataDirectSOFT(@FFMNullable MemorySegment context, int buffer, int format, @FFMNullable MemorySegment data, int offset, int length);

    @FFMDefinition("void alSourcedDirectSOFT(ALCcontext* context, ALuint source, ALenum param, ALdouble value)")
    void SourcedDirectSOFT(@FFMNullable MemorySegment context, int source, int param, double value);

    @FFMDefinition("void alSource3dDirectSOFT(ALCcontext* context, ALuint source, ALenum param, ALdouble value1, ALdouble value2, ALdouble value3)")
    void Source3dDirectSOFT(@FFMNullable MemorySegment context, int source, int param, double value1, double value2, double value3);

    @FFMDefinition("void alSourcedvDirectSOFT(ALCcontext* context, ALuint source, ALenum param, const ALdouble* values)")
    void SourcedvDirectSOFT(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetSourcedDirectSOFT(ALCcontext* context, ALuint source, ALenum param, ALdouble* value)")
    void GetSourcedDirectSOFT(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetSource3dDirectSOFT(ALCcontext* context, ALuint source, ALenum param, ALdouble* value1, ALdouble* value2, ALdouble* value3)")
    void GetSource3dDirectSOFT(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetSourcedvDirectSOFT(ALCcontext* context, ALuint source, ALenum param, ALdouble* values)")
    void GetSourcedvDirectSOFT(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alSourcei64DirectSOFT(ALCcontext* context, ALuint source, ALenum param, ALint64SOFT value)")
    void Sourcei64DirectSOFT(@FFMNullable MemorySegment context, int source, int param, long value);

    @FFMDefinition("void alSource3i64DirectSOFT(ALCcontext* context, ALuint source, ALenum param, ALint64SOFT value1, ALint64SOFT value2, ALint64SOFT value3)")
    void Source3i64DirectSOFT(@FFMNullable MemorySegment context, int source, int param, long value1, long value2, long value3);

    @FFMDefinition("void alSourcei64vDirectSOFT(ALCcontext* context, ALuint source, ALenum param, const ALint64SOFT* values)")
    void Sourcei64vDirectSOFT(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetSourcei64DirectSOFT(ALCcontext* context, ALuint source, ALenum param, ALint64SOFT* value)")
    void GetSourcei64DirectSOFT(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetSource3i64DirectSOFT(ALCcontext* context, ALuint source, ALenum param, ALint64SOFT* value1, ALint64SOFT* value2, ALint64SOFT* value3)")
    void GetSource3i64DirectSOFT(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetSourcei64vDirectSOFT(ALCcontext* context, ALuint source, ALenum param, ALint64SOFT* values)")
    void GetSourcei64vDirectSOFT(@FFMNullable MemorySegment context, int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alDeferUpdatesDirectSOFT(ALCcontext* context)")
    void DeferUpdatesDirectSOFT(@FFMNullable MemorySegment context);

    @FFMDefinition("void alProcessUpdatesDirectSOFT(ALCcontext* context)")
    void ProcessUpdatesDirectSOFT(@FFMNullable MemorySegment context);

    @FFMDefinition("const ALchar* alGetStringiDirectSOFT(ALCcontext* context, ALenum pname, ALsizei index)")
    MemorySegment GetStringiDirectSOFT(@FFMNullable MemorySegment context, int pname, int index);

    @FFMDefinition("void alEventControlDirectSOFT(ALCcontext* context, ALsizei count, const ALenum* types, ALboolean enable)")
    void EventControlDirectSOFT(@FFMNullable MemorySegment context, int count, @FFMNullable MemorySegment types, boolean enable);

    @FFMDefinition("void alEventCallbackDirectSOFT(ALCcontext* context, ALEVENTPROCSOFT callback, void* userParam)")
    void EventCallbackDirectSOFT(@FFMNullable MemorySegment context, @FFMNullable MemorySegment callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("void alEventCallbackDirectSOFT(ALCcontext* context, ALEVENTPROCSOFT callback, void* userParam)")
    void EventCallbackDirectSOFT(@Nullable Arena arena, @FFMNullable MemorySegment context, @Nullable ALEventProcSOFT callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("void* alGetPointerDirectSOFT(ALCcontext* context, ALenum pname)")
    MemorySegment GetPointerDirectSOFT(@FFMNullable MemorySegment context, int pname);

    @FFMDefinition("void alGetPointervDirectSOFT(ALCcontext* context, ALenum pname, void** values)")
    void GetPointervDirectSOFT(@FFMNullable MemorySegment context, int pname, @FFMNullable MemorySegment values);

    @FFMDefinition("void alBufferCallbackDirectSOFT(ALCcontext* context, ALuint buffer, ALenum format, ALsizei freq, ALBUFFERCALLBACKTYPESOFT callback, ALvoid* userptr)")
    void BufferCallbackDirectSOFT(@FFMNullable MemorySegment context, int buffer, int format, int freq, @FFMNullable MemorySegment callback, @FFMNullable MemorySegment userptr);

    @FFMDefinition("void alBufferCallbackDirectSOFT(ALCcontext* context, ALuint buffer, ALenum format, ALsizei freq, ALBUFFERCALLBACKTYPESOFT callback, ALvoid* userptr)")
    void BufferCallbackDirectSOFT(@Nullable Arena arena, @FFMNullable MemorySegment context, int buffer, int format, int freq, @Nullable ALBufferCallbackTypeSOFT callback, @FFMNullable MemorySegment userptr);

    @FFMDefinition("void alGetBufferPtrDirectSOFT(ALCcontext* context, ALuint buffer, ALenum param, ALvoid** ptr)")
    void GetBufferPtrDirectSOFT(@FFMNullable MemorySegment context, int buffer, int param, @FFMNullable MemorySegment ptr);

    @FFMDefinition("void alGetBuffer3PtrDirectSOFT(ALCcontext* context, ALuint buffer, ALenum param, ALvoid** ptr0, ALvoid** ptr1, ALvoid** ptr2)")
    void GetBuffer3PtrDirectSOFT(@FFMNullable MemorySegment context, int buffer, int param, @FFMNullable MemorySegment ptr0, @FFMNullable MemorySegment ptr1, @FFMNullable MemorySegment ptr2);

    @FFMDefinition("void alGetBufferPtrvDirectSOFT(ALCcontext* context, ALuint buffer, ALenum param, ALvoid** ptr)")
    void GetBufferPtrvDirectSOFT(@FFMNullable MemorySegment context, int buffer, int param, @FFMNullable MemorySegment ptr);

    @FFMDefinition("void alSourcePlayAtTimeDirectSOFT(ALCcontext* context, ALuint source, ALint64SOFT start_time)")
    void SourcePlayAtTimeDirectSOFT(@FFMNullable MemorySegment context, int source, long start_time);

    @FFMDefinition("void alSourcePlayAtTimevDirectSOFT(ALCcontext* context, ALsizei n, const ALuint* sources, ALint64SOFT start_time)")
    void SourcePlayAtTimevDirectSOFT(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment sources, long start_time);

    @FFMDefinition("ALenum EAXSetDirect(ALCcontext* context, const struct _GUID * property_set_id, ALuint property_id, ALuint source_id, ALvoid* value, ALuint value_size)")
    @FFMNoPrefix
    int EAXSetDirect(@FFMNullable MemorySegment context, @FFMNullable MemorySegment property_set_id, int property_id, int source_id, @FFMNullable MemorySegment value, int value_size);

    @FFMDefinition("ALenum EAXGetDirect(ALCcontext* context, const struct _GUID * property_set_id, ALuint property_id, ALuint source_id, ALvoid* value, ALuint value_size)")
    @FFMNoPrefix
    int EAXGetDirect(@FFMNullable MemorySegment context, @FFMNullable MemorySegment property_set_id, int property_id, int source_id, @FFMNullable MemorySegment value, int value_size);

    @FFMDefinition("ALboolean EAXSetBufferModeDirect(ALCcontext* context, ALsizei n, const ALuint* buffers, ALint value)")
    @FFMNoPrefix
    boolean EAXSetBufferModeDirect(@FFMNullable MemorySegment context, int n, @FFMNullable MemorySegment buffers, int value);

    @FFMDefinition("ALenum EAXGetBufferModeDirect(ALCcontext* context, ALuint buffer, ALint* pReserved)")
    @FFMNoPrefix
    int EAXGetBufferModeDirect(@FFMNullable MemorySegment context, int buffer, @FFMNullable MemorySegment pReserved);


    static ALExt create(SymbolLookup lookup) {
        OpenALLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(ALExt.class, cfg);
    }

    static ALExt load() {
        return create(OpenALLibrary.lookup());
    }

}
