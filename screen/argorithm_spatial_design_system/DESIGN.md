---
name: ARgorithm Spatial Design System
colors:
  surface: '#131318'
  surface-dim: '#131318'
  surface-bright: '#39383e'
  surface-container-lowest: '#0e0e13'
  surface-container-low: '#1b1b20'
  surface-container: '#1f1f25'
  surface-container-high: '#2a292f'
  surface-container-highest: '#35343a'
  on-surface: '#e4e1e9'
  on-surface-variant: '#bac9cc'
  inverse-surface: '#e4e1e9'
  inverse-on-surface: '#303036'
  outline: '#849396'
  outline-variant: '#3b494c'
  surface-tint: '#00daf3'
  primary: '#c3f5ff'
  on-primary: '#00363d'
  primary-container: '#00e5ff'
  on-primary-container: '#00626e'
  inverse-primary: '#006875'
  secondary: '#cdbdff'
  on-secondary: '#370096'
  secondary-container: '#5203d5'
  on-secondary-container: '#c0acff'
  tertiary: '#b1ffbf'
  on-tertiary: '#003918'
  tertiary-container: '#22ef7e'
  on-tertiary-container: '#006731'
  error: '#ffb4ab'
  on-error: '#690005'
  error-container: '#93000a'
  on-error-container: '#ffdad6'
  primary-fixed: '#9cf0ff'
  primary-fixed-dim: '#00daf3'
  on-primary-fixed: '#001f24'
  on-primary-fixed-variant: '#004f58'
  secondary-fixed: '#e8deff'
  secondary-fixed-dim: '#cdbdff'
  on-secondary-fixed: '#20005f'
  on-secondary-fixed-variant: '#4f00d0'
  tertiary-fixed: '#62ff96'
  tertiary-fixed-dim: '#00e475'
  on-tertiary-fixed: '#00210b'
  on-tertiary-fixed-variant: '#005226'
  background: '#131318'
  on-background: '#e4e1e9'
  surface-variant: '#35343a'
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
    fontWeight: '600'
    lineHeight: 40px
    letterSpacing: -0.01em
  headline-lg-mobile:
    fontFamily: Space Grotesk
    fontSize: 28px
    fontWeight: '600'
    lineHeight: 36px
  headline-md:
    fontFamily: Space Grotesk
    fontSize: 24px
    fontWeight: '600'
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
  label-md:
    fontFamily: Geist
    fontSize: 14px
    fontWeight: '500'
    lineHeight: 20px
    letterSpacing: 0.05em
  code-sm:
    fontFamily: Geist
    fontSize: 13px
    fontWeight: '400'
    lineHeight: 18px
rounded:
  sm: 0.25rem
  DEFAULT: 0.5rem
  md: 0.75rem
  lg: 1rem
  xl: 1.5rem
  full: 9999px
spacing:
  base: 4px
  xs: 8px
  sm: 16px
  md: 24px
  lg: 32px
  xl: 48px
  margin-mobile: 20px
  gutter-mobile: 12px
---

## Brand & Style

The design system is engineered to evoke the feeling of a high-fidelity head-up display (HUD) found in advanced spatial computing environments. It targets developers and students exploring augmented reality algorithms, demanding an aesthetic that feels both technical and immersive.

The visual style is a fusion of **Glassmorphism** and **Cyber-Futurism**. It utilizes deep, multi-layered backgrounds to create a sense of infinite "space" depth. Interface elements are treated as floating glass panes with luminous edges, suggesting they are projected rather than printed. High-contrast accents and glowing states provide immediate feedback, simulating the responsive nature of an AR overlay.

## Colors

The palette is anchored in a "Deep Space" black to maximize the visual impact of light-based components and reduce eye strain in low-light environments.

- **Primary (Electric Cyan):** Used for interactive elements, progress indicators, and primary call-to-actions. It represents data and connectivity.
- **Secondary (Neon Violet):** Used for advanced algorithm nodes, secondary branding elements, and decorative accents that denote "logic" or "AI."
- **Surface Strategy:** Backgrounds use `#0A0A0F`, while floating containers use a translucent variant of the Dark Navy (`#0F0F1A` at 60-80% opacity) to create a sense of depth and spatial layering.
- **Feedback:** Use Bright Green for successful compilation or algorithm completion, and Amber for runtime warnings or syntax errors.

## Typography

The typography system balances technical precision with high-impact display. 

**Space Grotesk** is utilized for headings to provide a geometric, futuristic character that feels engineered. **Inter** serves as the primary body face for its exceptional legibility during dense technical reading. **Geist** is reserved for labels and code snippets, providing a monospaced, developer-centric feel that aligns with the "algorithm" theme.

All headlines should be set with tighter tracking to maintain a compact, "tech" appearance, while labels should utilize uppercase and slightly increased letter spacing for a UI-component aesthetic.

## Layout & Spacing

This design system uses a fluid vertical rhythm based on an **8px grid**, allowing for precise alignment of technical data. 

On mobile devices, a **4-column fluid grid** is employed with 20px side margins. Layouts should prioritize vertical scrolling for content, but utilize horizontal "cards" or "carousels" for spatial object libraries. Components are allowed to "bleed" into the margins when using glassmorphic effects to emphasize the feeling of an infinite spatial canvas.

## Elevation & Depth

Depth is not conveyed through traditional drop shadows but through **luminosity and blur**.

- **Z-Index 0 (Background):** Pure `#0A0A0F`.
- **Z-Index 1 (Panels):** Dark Navy `#0F0F1A` with a 20px Backdrop Blur. Edges have a 1px inner stroke of Primary Cyan at 10% opacity.
- **Z-Index 2 (Interactive/Floating):** Higher transparency, increased Backdrop Blur (40px). Edges have a 1px outer glow (Primary Cyan) to simulate light refraction.
- **Z-Index 3 (Modals/Overlays):** These elements should cast a diffuse, tinted ambient shadow (Primary Cyan, 20% opacity, 40px blur) onto the layers beneath them.

## Shapes

The shape language is consistently "Soft-Tech." The standard **16px (rounded-lg)** radius is applied to all primary containers and cards to avoid the harshness of brutalist geometry while maintaining a modern, sophisticated silhouette. 

Smaller elements like chips and tags use a full **pill-shape** to distinguish them as discrete, draggable interactive objects. Input fields and buttons follow the standard 16px radius for visual harmony.

## Components

### Buttons
- **Primary:** Gradient background (Primary Cyan to Secondary Violet), 16px radius, with a subtle outer glow of the same gradient. Text is bold and high-contrast.
- **Secondary (Ghost):** 1px Electric Cyan border, transparent background with backdrop blur.

### Glassmorphic Cards
- Containers for algorithm modules. Use a semi-transparent Dark Navy fill.
- Top-left corner features a 3D icon motif or a geometric glyph representing the algorithm category (e.g., "Sort", "Pathfinding").

### Input Fields
- Dark Navy background, 1px Primary Cyan border that glows more intensely on focus. 
- Use Geist for input text to reinforce the "coding" environment feel.

### Futuristic Navigation Bar
- A bottom-docked, floating glass pane. 
- Icons are 3D-styled or multi-layered vectors that glow when active.
- Background blur should be high (30px+) to allow the content behind it to melt away as it scrolls.

### Algorithm Nodes
- Small, circular or hexagonal chips used in visual programming interfaces. 
- Use Secondary Violet for logic nodes and Success Green for output nodes.