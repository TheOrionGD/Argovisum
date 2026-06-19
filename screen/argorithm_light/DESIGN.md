---
name: ARgorithm Light
colors:
  surface: '#f9f9fe'
  surface-dim: '#d9dade'
  surface-bright: '#f9f9fe'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#f3f3f8'
  surface-container: '#ededf2'
  surface-container-high: '#e8e8ed'
  surface-container-highest: '#e2e2e7'
  on-surface: '#1a1c1f'
  on-surface-variant: '#3c494c'
  inverse-surface: '#2e3034'
  inverse-on-surface: '#f0f0f5'
  outline: '#6c797d'
  outline-variant: '#bbc9cd'
  surface-tint: '#006879'
  primary: '#006879'
  on-primary: '#ffffff'
  primary-container: '#00b8d4'
  on-primary-container: '#00444f'
  inverse-primary: '#49d7f4'
  secondary: '#4b00cc'
  on-secondary: '#ffffff'
  secondary-container: '#641cfe'
  on-secondary-container: '#daceff'
  tertiary: '#006e2a'
  on-tertiary: '#ffffff'
  tertiary-container: '#00c250'
  on-tertiary-container: '#004819'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#a8edff'
  primary-fixed-dim: '#49d7f4'
  on-primary-fixed: '#001f26'
  on-primary-fixed-variant: '#004e5b'
  secondary-fixed: '#e7deff'
  secondary-fixed-dim: '#ccbdff'
  on-secondary-fixed: '#1f0060'
  on-secondary-fixed-variant: '#4d00d2'
  tertiary-fixed: '#69ff87'
  tertiary-fixed-dim: '#3ce36a'
  on-tertiary-fixed: '#002108'
  on-tertiary-fixed-variant: '#00531e'
  background: '#f9f9fe'
  on-background: '#1a1c1f'
  surface-variant: '#e2e2e7'
typography:
  headline-xl:
    fontFamily: Space Grotesk
    fontSize: 40px
    fontWeight: '700'
    lineHeight: 48px
    letterSpacing: -0.02em
  headline-lg:
    fontFamily: Space Grotesk
    fontSize: 32px
    fontWeight: '700'
    lineHeight: 40px
    letterSpacing: -0.01em
  headline-lg-mobile:
    fontFamily: Space Grotesk
    fontSize: 28px
    fontWeight: '700'
    lineHeight: 36px
  headline-md:
    fontFamily: Space Grotesk
    fontSize: 24px
    fontWeight: '700'
    lineHeight: 32px
  body-lg:
    fontFamily: Inter
    fontSize: 18px
    fontWeight: '400'
    lineHeight: 28px
  body-md:
    fontFamily: Inter
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
  body-sm:
    fontFamily: Inter
    fontSize: 14px
    fontWeight: '400'
    lineHeight: 20px
  label-md:
    fontFamily: Geist
    fontSize: 14px
    fontWeight: '500'
    lineHeight: 20px
    letterSpacing: 0.02em
  label-sm:
    fontFamily: Geist
    fontSize: 12px
    fontWeight: '500'
    lineHeight: 16px
    letterSpacing: 0.05em
rounded:
  sm: 0.25rem
  DEFAULT: 0.5rem
  md: 0.75rem
  lg: 1rem
  xl: 1.5rem
  full: 9999px
spacing:
  base: 4px
  xs: 4px
  sm: 8px
  md: 16px
  lg: 24px
  xl: 32px
  2xl: 48px
  gutter: 16px
  margin-mobile: 16px
  margin-desktop: 40px
---

## Brand & Style

The design system for this product is engineered for a technical yet accessible augmented reality and algorithmic visualization platform. The brand personality is **innovative, precise, and forward-looking**, balancing the complex nature of data with a clean, high-legibility interface.

The design style is a hybrid of **Minimalism and subtle Glassmorphism**. It utilizes a "Light Tech" aesthetic—relying on generous whitespace, high-contrast functional colors, and crisp geometry. While the background remains grounded and stable, interactive layers use soft depth and pill-shaped geometry to suggest a tactile, modern software environment. The emotional response should be one of clarity and confidence, ensuring that complex mathematical or spatial data feels approachable.

## Colors

The palette is optimized for high-clarity light mode environments. 

- **Primary (Deep Cyan):** Used for primary actions, active states, and core branding elements. It provides a technical, "electric" feel against the neutral backdrop.
- **Secondary (Deep Violet):** Reserved for secondary features, accent highlights, and distinguishing between different algorithmic data types.
- **Tertiary (Deep Green):** Utilized for success states, "go" actions, and positive trend visualizations.
- **Neutral/Surface:** The system uses a layered approach to whites and off-whites. The background is a cool-toned `#F5F5FA`, while active surfaces are pure `#FFFFFF` to create immediate visual separation. `#1A1A2E` (Ink) serves as the primary high-contrast color for text to ensure AAA accessibility.

## Typography

This design system employs a tiered typographic scale to manage information density:

1.  **Headlines (Space Grotesk):** Chosen for its geometric, technical character. It should be used for page titles and major section headers to anchor the brand's innovative tone.
2.  **Body (Inter):** A workhorse typeface for long-form content and data descriptions. It provides exceptional legibility at standard sizes.
3.  **Labels (Geist):** A developer-centric font used for functional UI elements like button text, input labels, and monospaced data values. Its medium weight and precise spacing help differentiate "control" text from "content" text.

## Layout & Spacing

The layout follows a **Fluid Grid** model with strict adherence to a 4px baseline shift. 

- **Mobile:** 4-column grid with 16px margins and 16px gutters.
- **Desktop:** 12-column grid with 40px margins and 24px gutters. The content width is capped at 1440px to maintain readability.

Spacing is used to create visual grouping. Elements within a component (e.g., an icon and a label) should use `sm` (8px) spacing, while sections of a page should be separated by `xl` (32px) or `2xl` (48px) units.

## Elevation & Depth

This design system uses **Ambient Shadows** to create a sense of floating layers on the `#F5F5FA` background. Depth is communicated through two primary tiers:

1.  **Elevation-1 (Cards/Low-level containers):** `rgba(0, 0, 0, 0.05) 0px 4px 12px`. This provides a soft lift from the background without creating harsh contrast.
2.  **Elevation-2 (Navigation/Floating Modals):** `rgba(0, 0, 0, 0.08) 0px 8px 24px`. This is used for high-priority elements that sit above the rest of the UI, such as the bottom navigation pill or dialogue boxes.

Additionally, use **Tonal Layering** by placing pure white components on the light grey background to create hierarchy without relying solely on shadows.

## Shapes

The shape language is **Rounded and Organic**, intended to soften the "tech-heavy" nature of algorithms.

- **Standard (12px - 16px):** Used for cards and input fields to feel modern and friendly.
- **Pill (Maximum rounding):** Used for all interactive triggers, including buttons, chips, and the navigation bar, to signal "touchability" and movement.

## Components

### Buttons
- **Primary:** Pill-shaped (24px+ rounding), background `#00B8D4`, text `#FFFFFF`. Includes a `2px` inner glow (subtle lighter top border or inset shadow) to give a tactile, glass-like finish.
- **Secondary:** Pill-shaped, background `#EEEEF6`, text `#1A1A2E`.

### Cards
- **Base:** `#FFFFFF` background, 16px corner radius, Elevation-1 shadow.
- **Header:** Use `Space Grotesk` at `md` size with a 16px padding from the top and sides.

### Inputs
- **Text Fields:** `#FFFFFF` background, `12px` rounding, and a `#D0D0E0` border. On focus, the border should transition to `#00B8D4` (Primary) with a 2px stroke.

### Navigation
- **Bottom Bar:** A floating pill-shaped container sitting 16px from the bottom of the screen. Background `#FFFFFF`, Elevation-2 shadow. Icons should be monochrome with the active state using the Primary color.

### Chips & Tags
- **Data Tags:** Small pill shapes using 8px horizontal padding, `#EEEEF6` background, and `Geist` labels for a technical feel.